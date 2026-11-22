package com.barlinc.unusual_prehistory.data;

import com.barlinc.unusual_prehistory.registry.UP2Recipes;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

@SuppressWarnings("deprecation")
public class TransmogrificationBuilder {

    private final Ingredient input;
    private final RecipeSerializer<?> type;
    private final Item output;
    private final float experience;
    private final int processingTime;

    public TransmogrificationBuilder(RecipeSerializer<?> type, Ingredient input, Item output, int processingTime) {
        this(type, input, output, 0.0F, processingTime);
    }

    public TransmogrificationBuilder(RecipeSerializer<?> type, Ingredient input, Item output, float experience, int processingTime) {
        this.type = type;
        this.input = input;
        this.output = output;
        this.experience = experience;
        this.processingTime = processingTime;
    }

    public static TransmogrificationBuilder transmogrification(Ingredient dna, Item output, int processingTime) {
        return transmogrification(dna, output, 0.0F, processingTime);
    }

    public static TransmogrificationBuilder transmogrification(Ingredient dna, Item output, float experience, int processingTime) {
        return new TransmogrificationBuilder(UP2Recipes.TRANSMOGRIFICATION_SERIALIZER.get(), dna, output, experience, processingTime);
    }

    public void save(Consumer<FinishedRecipe> consumer, ResourceLocation resourceLocation) {
        consumer.accept(new TransmogrificationBuilder.Result(resourceLocation, this.type, this.input, this.output, this.experience, this.processingTime));
    }

    public record Result(ResourceLocation resourceLocation, RecipeSerializer<?> type, Ingredient input, Item output, float experience, int processingTime) implements FinishedRecipe {

        public void serializeRecipeData(JsonObject jsonObject) {
            jsonObject.add("input", input.toJson());
            jsonObject.addProperty("experience", experience);
            jsonObject.addProperty("processing_time", processingTime);
            JsonObject jsonobject = new JsonObject();
            jsonobject.addProperty("item", BuiltInRegistries.ITEM.getKey(this.output).toString());
            jsonObject.add("output", jsonobject);
        }

        public @NotNull ResourceLocation getId() {
            return this.resourceLocation;
        }

        public @NotNull RecipeSerializer<?> getType() {
            return this.type;
        }

        @Nullable
        public JsonObject serializeAdvancement() {
            JsonObject advancement = new JsonObject();
            advancement.addProperty("parent", "minecraft:recipes/root");

            JsonArray inputItemIds = new JsonArray();
            for (ItemStack stack : input.getItems()) {
                inputItemIds.add(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
            }

            JsonObject inputPredicate = new JsonObject();
            inputPredicate.add("items", inputItemIds);
            JsonArray inputPredicates = new JsonArray();
            inputPredicates.add(inputPredicate);
            JsonObject inputConditions = new JsonObject();
            inputConditions.add("items", inputPredicates);
            JsonObject hasInput = new JsonObject();
            hasInput.addProperty("trigger", "minecraft:inventory_changed");
            hasInput.add("conditions", inputConditions);

            JsonObject recipeConditions = new JsonObject();
            recipeConditions.addProperty("recipe", resourceLocation.toString());
            JsonObject hasRecipe = new JsonObject();
            hasRecipe.addProperty("trigger", "minecraft:recipe_unlocked");
            hasRecipe.add("conditions", recipeConditions);

            String inputCriterionName = inputItemIds.size() > 0
                    ? "has_" + BuiltInRegistries.ITEM.getKey(input.getItems()[0].getItem()).getPath()
                    : "has_input";
            JsonObject criteria = new JsonObject();
            criteria.add(inputCriterionName, hasInput);
            criteria.add("has_the_recipe", hasRecipe);
            advancement.add("criteria", criteria);

            JsonArray alternatives = new JsonArray();
            alternatives.add("has_the_recipe");
            alternatives.add(inputCriterionName);
            JsonArray requirements = new JsonArray();
            requirements.add(alternatives);
            advancement.add("requirements", requirements);

            JsonArray recipes = new JsonArray();
            recipes.add(resourceLocation.toString());
            JsonObject rewards = new JsonObject();
            rewards.add("recipes", recipes);
            advancement.add("rewards", rewards);
            return advancement;
        }

        @Nullable
        public ResourceLocation getAdvancementId() {
            return resourceLocation.withPrefix("recipes/");
        }
    }
}