package com.platypushasnohat.average_prehistory.datagen;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.registry.APSoundEvents;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SoundDefinition;
import net.minecraftforge.common.data.SoundDefinitionsProvider;

import java.util.function.Supplier;

@SuppressWarnings("SameParameterValue")
public class APSoundDefinitionsProvider extends SoundDefinitionsProvider {

    public APSoundDefinitionsProvider(PackOutput packOutput, ExistingFileHelper helper) {
        super(packOutput, AveragePrehistory.MOD_ID, helper);
    }

    @Override
    public void registerSounds() {
        this.sound(APSoundEvents.TYRANNOSAURUS_HURT,
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/hurt1")),
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/hurt2"))
        );
        this.sound(APSoundEvents.TYRANNOSAURUS_DEATH,
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/death1"))
        );
        this.sound(APSoundEvents.TYRANNOSAURUS_IDLE,
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/idle1")),
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/idle2"))
        );
        this.sound(APSoundEvents.TYRANNOSAURUS_BITE,
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/bite1")),
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/bite2"))
        );
        this.sound(APSoundEvents.TYRANNOSAURUS_STEP,
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/step1")),
                sound(AveragePrehistory.modPrefix("entity/tyrannosaurus/step2"))
        );
    }

    private void soundDefinition(Supplier<SoundEvent> soundEvent, String subtitle, SoundDefinition.Sound... sounds) {
        this.add(soundEvent.get(), SoundDefinition.definition().subtitle("subtitles." + subtitle).with(sounds));
    }

    private void sound(Supplier<SoundEvent> soundEvent, SoundDefinition.Sound... sounds){
        this.soundDefinition(soundEvent, soundEvent.get().getLocation().getPath(), sounds);
    }
}
