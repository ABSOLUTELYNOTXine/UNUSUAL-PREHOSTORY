# Model Animation Lab — standalone viewer specification

Status: requirements updated; standalone Forge project not yet provisioned.
Target: Minecraft 1.20.1 / Forge 47.x / Java 17.
Purpose: a reusable in-game laboratory for importing, spawning and previewing models, textures and animations without writing a dedicated Java entity for every asset set.

## Project boundary

- The viewer is a separate Forge mod and a separate project/repository.
- Do not add viewer entities, debug commands, keybinds, renderers or experimental UI code to UNUSUAL-PREHOSTORY main.
- The viewer can be installed alongside UP3 and other Forge 1.20.1 mods.
- Imported files remain external to the JAR so they can be replaced without rebuilding the viewer.
- The viewer is an inspection tool. Imported preview entities have no gameplay AI, combat, health logic or natural spawning.

## User-facing import folder

The mod creates this directory automatically on first launch:

```text
.minecraft/
└── config/
    └── model_animation_lab/
        └── packs/
            ├── Velociraptor/
            │   ├── model/
            │   │   └── velociraptor.geo.json
            │   ├── texture/
            │   │   ├── normal.png
            │   │   └── spotted.png
            │   └── animations/
            │       └── velociraptor.animation.json
            └── Triceratops/
                ├── model/
                ├── texture/
                └── animations/
```

Each immediate child directory under `packs/` is one import pack. The user only needs to create the three subfolders and copy the source files into them.

### Automatic discovery and combination

- `model/`: discover model geometry JSON files.
- `texture/`: discover PNG textures and expose them as selectable skins/atlases.
- `animations/`: read every supported animation JSON file and merge its named clips into one animation list.
- The pack directory name becomes the pack name shown in the UI.
- The loader links animations to the selected model by bone names. Texture dimensions and UV data come from the model file.
- Files do not need identical filenames. The pack folder is the grouping boundary.
- Duplicate animation identifiers, missing textures, malformed JSON and references to unknown bones must be reported in the UI rather than silently ignored.
- A Reload button rescans the folder and replaces the selected pack data without restarting Minecraft. The first implementation may reload on demand; automatic filesystem watching is optional.

## Initial supported format

MVP input:
- Blockbench Bedrock geometry JSON (`*.geo.json`, Bedrock `minecraft:geometry` structure).
- Blockbench Bedrock animation JSON (`*.animation.json`, Bedrock `animations` structure).
- PNG textures.

The first implementation must parse geometry, bones, pivots, cube dimensions, UVs, animation channels, keyframes, animation length and loop settings. The parser must preserve authored data and must not invent missing animations.

GeckoLib-specific JSON variants, Java model classes and other formats are separate format adapters, not assumed to work automatically. In particular, arbitrary `.java` source cannot be dynamically loaded and executed as a model. AP Triceratops/Tyrannosaurus Java model and animation classes therefore need a dedicated adapter or an explicit conversion path.

## Main interface

The main screen contains:
- imported pack selector;
- model selector when a pack contains multiple geometry files;
- texture/skin selector;
- animation selector populated from every discovered animation file;
- preview viewport;
- Play, Pause, Stop and Reset;
- Loop / Once mode;
- playback speed;
- timeline scrubber and small time-step controls;
- Reload Files;
- Spawn Preview and Remove Preview;
- camera orbit, zoom and reset;
- optional bone hierarchy and pivot display.

The UI should show which model, texture and animation file supplied the currently selected content. Parse errors should identify the pack and filename.

## Preview behavior

- A selected pack can be previewed in the lab screen and spawned as a local test entity in the world.
- Preview entities are client-side inspection objects; they do not have AI, health, combat, drops, breeding, persistence or natural spawn rules.
- Selecting a new pack or animation resets the previous pose cleanly.
- One animation must not leave bone transforms behind when the next animation starts.
- Multiple animation clips may be layered only when the user explicitly enables that behavior; default playback is one selected clip at a time.
- Camera controls must allow orbiting and zooming around the whole model.

## Animation Lab content validation

The AP Triceratops/Tyrannosaurus inspection remains a required use case, but not a reason to hard-code those two species into the generic importer.

Retain all 40 authored AP definitions from pinned commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`: 16 Triceratops and 24 Tyrannosaurus. No animation may be deleted because it is not currently wired by the donor model. Since these assets are Java-defined, they must be supplied through a dedicated Java adapter or a verified conversion; Bedrock JSON support alone does not satisfy this AP-specific acceptance case.

### Triceratops — 16 definitions

Currently referenced by the active model:
- `BABY_TRANSFORM`
- `IDLE`
- `WALK`
- `SWIM`

Present in source but not currently referenced by `TriceratopsModel.setupAnim`:
- `SHAKE_BLEND`
- `GRAZE_BLEND`
- `CHATTER_BLEND`
- `SIT_START`
- `SIT`
- `SIT_END`
- `RUN`
- `ATTACK_STOMP`
- `WARN_BLEND`
- `CHARGE`
- `SWIPE_LEFT_BLEND`
- `SWIPE_RIGHT_BLEND`

### Tyrannosaurus — 24 definitions

Currently referenced by the active model:
- `BABY_TRANSFORM`
- `IDLE`
- `WALK`
- `SWIM`
- `KNOCKOUT_START`
- `KNOCKOUT`
- `KNOCKOUT_END`
- `BITE_BLEND1`
- `BITE_BLEND2`
- `MAUL_START`
- `STOMP_RIGHT`
- `STOMP_LEFT`
- `CHARGE_MAUL`
- `MAUL_END`
- `TACKLE_STANDALONE`
- `MAUL_FAIL`
- `SIT_START`
- `SIT`
- `SIT_END`
- `ROAR_BLEND`

Present in source but not currently referenced by `TyrannosaurusModel.setupAnim`:
- `HOLD_START_BLEND`
- `HOLD_BLEND`
- `HOLD_END_BLEND`
- `SHAKE_BLEND`

The viewer must not assign gameplay triggers to clips based only on their names. The developer decides their intended use after visual inspection.

## Development order

1. Create the standalone Forge 1.20.1 / Java 17 project and its config/packs directory.
2. Implement folder scanning, pack grouping and detailed validation.
3. Implement Bedrock geometry + PNG loading and a static 3D preview.
4. Implement Bedrock animation parsing and accurate playback controls.
5. Add local world preview spawn/remove.
6. Add bone hierarchy, pivot/keyframe inspection and live reload improvements.
7. Add format adapters as needed, including the AP Java animation adapter.

## Acceptance criteria

1. A user can create a pack by making `model/`, `texture/` and `animations/` folders and copying files into them.
2. The pack appears in the UI without manual registration or editing a Java class.
3. All compatible texture and animation files are discovered automatically.
4. The selected model renders with correct geometry, bone hierarchy and UV mapping.
5. Every supported animation can be played, paused, reset, looped, speed-adjusted and scrubbed.
6. A test entity can be spawned locally and removed without gameplay side effects.
7. Reloading changed files does not require restarting Minecraft.
8. Invalid files produce actionable errors and do not crash the game.
9. All 40 AP clips remain preserved and can be reviewed once the Java adapter/conversion path is implemented.
10. CI compiles the exact source commit on a GitHub-hosted Windows runner with Java 17.

## Provisioning limitation

The available connected GitHub actions can read and write to existing repositories but do not expose repository creation. The project must remain separate from UP3 main; do not substitute a folder in the UP3 runtime source tree for the standalone mod.


## Visual design and navigation — 2026-12-04

### Design direction

The interface should feel like a small focused 3D workbench, not a giant professional editor and not a Minecraft inventory screen filled with dozens of buttons.

- Dark neutral graphite surfaces; one quiet teal/cyan accent for the selected item and active playback.
- Off-white primary text, muted secondary labels, amber warnings and red errors.
- Minecraft's default font for consistency with the game.
- Consistent compact spacing, clear panel headings and restrained borders.
- No ornamental gradients, excessive icons, animated menu flourishes or large decorative cards.
- Keep the model preview as the visual focus. Controls should never cover the model.

Suggested palette tokens (implementation may tune exact shades):
- Main background: `#171B21`
- Panel: `#20262E`
- Raised panel: `#29313B`
- Primary text: `#E7EDF3`
- Secondary text: `#A2ADB9`
- Accent: `#55C7B2`
- Warning: `#E0B35A`
- Error: `#E06C75`

### Main screen layout

Use one main screen with three columns and a shallow playback dock at the bottom:

```text
┌──────────────────────────────────────────────────────────────────────────────┐
│ MODEL LAB   /   Velociraptor                     3 models · 2 textures  [↻] │
├─────────────────┬──────────────────────────────────────┬─────────────────────┤
│ PACK / ASSETS   │                                      │ ANIMATIONS          │
│                 │                                      │                     │
│ Packs           │                                      │ Search clips...     │
│  Velociraptor   │            3D PREVIEW                │                     │
│  Triceratops    │                                      │ IDLE                │
│                 │       model on a floor grid          │ WALK                │
│ Models          │       orbit / zoom / reset           │ RUN                 │
│  velociraptor   │                                      │ CHATTER_BLEND       │
│                 │                                      │                     │
│ Textures        │                                      │ Source: raptor.json │
│  normal         │                                      │ Length: 2.40 sec    │
├─────────────────┴──────────────────────────────────────┴─────────────────────┤
│ [⏮] [▶ / II] [⏹] [↺]  Loop   Speed 1.0x   ─────●────────  1.20 / 2.40 sec   │
└──────────────────────────────────────────────────────────────────────────────┘
```

Panel responsibilities:

- **Top bar:** product name, current pack, discovered asset counts and one Reload button. Keep diagnostics behind a small status indicator instead of always showing a wall of text.
- **Left panel:** pack list, model selector and texture/skin selector. The currently selected pack is visibly highlighted.
- **Center viewport:** largest area of the screen. Render the model over a subtle floor grid with soft neutral lighting and a small XYZ axis indicator. The model should be framed automatically after selection.
- **Right panel:** searchable animation list. Group clips by source JSON filename when a pack has multiple animation files. The selected clip shows its source file, duration and loop metadata.
- **Bottom dock:** playback transport, loop mode, speed and timeline. Keep it compact and always in the same place.

The default screen must show the model at a useful size, not force the user to open another dialog before seeing anything.

### Viewport controls

- Left mouse drag: orbit camera.
- Mouse wheel: zoom.
- Middle mouse drag: pan camera.
- A small Reset Camera control restores the automatic framing.
- Optional toggles: floor grid, XYZ axes, bone names, pivots and wireframe.
- Clicking a bone in the hierarchy or viewport selects it and highlights that bone.
- Camera input must not accidentally trigger animation-list selection or other UI actions.

Use automatic model bounds to set the initial camera distance and target point. Large and tiny models should both be framed sensibly.

### Playback behavior

- Play/Pause, Stop, Restart and Loop/Once are separate, clearly labelled controls.
- The speed selector offers a short practical range, with `1.0x` as default.
- The timeline shows current time and total clip length, with visible keyframe markers where the format provides them.
- Scrubbing pauses playback while dragging and resumes only when the user presses Play again. Do not unexpectedly jump back to time zero.
- Step controls move by one preview frame; the preview frame rate is displayed or fixed and documented.
- A new clip starts from a clean base pose. Switching clips must clear transforms from the previous clip before applying the new one.
- The default mode plays one selected clip. Layering multiple clips is a later advanced mode, not an automatic guess.

### First-run and error states

When no packs exist, show a calm empty state:
- "No model packs found"
- The exact `config/model_animation_lab/packs` path
- One short example of the required `model/`, `texture/`, and `animations/` subfolders
- Buttons for Reload and Copy Folder Path

When a pack contains partial or invalid files:
- Keep valid models and textures available.
- Show a small warning count and a diagnostics panel with filename, line/field where available, and a plain-language reason.
- Do not hide the entire pack because one animation file is broken.
- Unknown animation bones are reported per clip. The clip may still be previewed for its valid channels, but the warning must remain visible.
- Duplicate clip identifiers must never silently overwrite one another; show both source filenames and require the user to select one or resolve the duplicate.

### Resolution and interaction priorities

- Design around the normal Minecraft GUI scale first, with a usable minimum window size.
- At narrow GUI widths, collapse the left and right panels into switchable tabs while keeping the preview visible.
- At very small heights, let the playback dock compact into a single row; do not shrink labels until they become unreadable.
- Important controls must have text labels or tooltips. Do not rely on icon-only buttons for core playback actions.
- Every screen must have a clear Back/Close action and must pause no unrelated world simulation beyond normal Minecraft screen behavior.

## Functional scope and implementation boundaries

### MVP — first usable build

1. Scan `config/model_animation_lab/packs/<PackName>/` and list each pack.
2. Discover all geometry JSON files, PNG textures and animation JSON files within the three agreed subfolders.
3. Render Bedrock geometry with correct bones, pivots, cubes, UV mapping and the selected texture.
4. Parse animation clips and play one clip accurately, including supported rotation, position and scale channels.
5. Provide play/pause/stop/restart, loop/once, speed and timeline scrubbing.
6. Allow switching models, textures and animations without restarting the game.
7. Provide Reload and actionable diagnostics.
8. Keep the code client-side; this is a visualisation tool, not a content/gameplay mod.

### Immediately after MVP

- Local world preview mode: place a client-only preview instance at a chosen position and remove it from the same UI. It must not register as a real mob, receive AI, collide with gameplay entities, save to the world or appear to other players.
- Bone hierarchy and selected-bone inspector.
- Keyframe markers and a basic per-bone channel view.
- Optional screenshot export for sharing a pose/clip.

The world preview should be built as a rendering-only client preview object. Avoid inserting fake entities into the authoritative world entity list or allocating network entity IDs just to display a model.

### Later / advanced features

- Play multiple clips as explicitly controlled layers with blend weights and clear override/additive semantics.
- Curve/channel inspection for position, rotation and scale.
- Bone visibility, freeze selected bone and compare two poses.
- Optional file watcher with debounced reload; manual Reload remains available as a reliable fallback.
- Additional adapters for GeckoLib assets, Java-defined AP models/animations or other formats.
- Pack metadata file (optional) for friendly display name, notes and default selections. The three required folders must remain sufficient; users must not be forced to author a manifest.

### Bedrock animation compatibility contract

- Start with numeric Bedrock channels and supported interpolation modes from the source JSON.
- Preserve keyframe timing, pre/post values, animation length, loop setting and bone hierarchy.
- Explicitly report unsupported Molang expressions, unsupported locator/effect tracks and unsupported interpolation rather than silently converting them to zero or dropping them.
- Support standard rotation, position and scale tracks first. Sound/particle/timeline effect tracks may be shown as markers before they are executed.
- Keep coordinate-system conversion and angle units centralised in the Bedrock adapter; do not scatter one-off axis fixes across the renderer.
- Model files and animation files may have different filenames. Pack membership, not matching filenames, is the default association rule.

### Technical structure

Keep responsibilities separated so format support does not infect the UI:

- **PackScanner:** file discovery, stable sorting and reload.
- **PackValidator:** JSON structure checks, missing resources, duplicate IDs and bone-reference diagnostics.
- **AssetCatalog:** immutable snapshot of discovered models, textures and clips for the selected pack.
- **BedrockGeometryAdapter:** Bedrock geometry JSON to a renderer-neutral bone/cube representation.
- **BedrockAnimationAdapter:** Bedrock animation JSON to renderer-neutral timed channels.
- **AnimationPlayer:** time, speed, loop, interpolation and clean pose reset.
- **PreviewRenderer:** lighting, camera, model drawing, grid and bone overlays.
- **PackScreen:** selection, viewport, clip list, transport and diagnostics.
- **WorldPreviewController:** optional client-only world preview, implemented after the screen preview is stable.

The UI must not parse JSON directly. Adapters must not depend on widgets or screen classes. Reloading a pack should build a new validated asset snapshot and swap it into the viewer atomically, so the screen never observes half-loaded assets.

### Performance and robustness

- Parse files off the render path; never read JSON or decode PNGs every frame.
- Cache decoded textures and parsed geometry; invalidate the relevant cache on Reload.
- Put sensible size limits on JSON and image assets and report an oversized file.
- Validate before allocating large GPU buffers or textures.
- Do not load arbitrary Java classes, scripts, JARs or executable code from a pack folder.
- A failed file must not crash Minecraft or invalidate unrelated assets.
- Keep the viewer usable without internet access or a remote asset service.


## Visual review and refined interface direction — 2026-12-04

This section supersedes earlier rough layout sketches where panel responsibilities conflict. Reference review included the Blockbench overview/interface, Microsoft Learn's Blockbench guidance, Blender Dope Sheet examples and Cascadeur's rig/viewport layout.

Visual references:
- Blockbench interface and panel overview: https://blockbench.net/wiki/guides/blockbench-overview-tips/
- Microsoft Learn, Blockbench concepts and bone/outliner explanation: https://learn.microsoft.com/en-us/minecraft/creator/documents/blockbench
- Blender Dope Sheet example: https://cgcookie.com/lessons/the-dopesheet
- Cascadeur interface reference: https://cascadeur.com/blog/general/app2top-interview-eugene-dyabin-talks-about-the-future-of-cascadeur-and-neural-networks

### Final design choice

Use a **viewport-first compact workbench**: Blockbench's clear separation of viewport and panels, Blender's readable keyframe lanes when needed, and Cascadeur's clear bone selection. Do not reproduce the full complexity of any of them.

The user should immediately see the model. The UI must not look like a Minecraft inventory, an admin dashboard full of giant cards, or a shrunken professional DCC application.

### Refined workspace layout

```text
┌────────────────────────────────────────────────────────────────────────────┐
│ [cube] MODEL LAB   [Velociraptor ▾]     1 model · 2 textures · 14 clips  ↻ │
├──────────────────┬───────────────────────────────────┬─────────────────────┤
│ ASSETS           │                                   │ ANIMATIONS | RIG    │
│                  │                                   │                     │
│ MODELS           │                                   │ Search animations   │
│ > raptor.geo     │                                   │                     │
│                  │           3D VIEWPORT             │ IDLE                │
│ TEXTURES         │                                   │ WALK                │
│ > normal.png     │          soft floor grid          │ RUN                 │
│   spotted.png    │                                   │ BITE                │
│                  │                                   │ CHATTER             │
│ PACKS            │                                   │                     │
│ > Velociraptor   │                                   │ Source: movement... │
│   Triceratops    │                                   │ Duration: 2.4 sec   │
├──────────────────┴───────────────────────────────────┴─────────────────────┤
│ [Reset] [Play/Pause] [Stop]   [Loop]  [0.5x ▾]     0:01.20 ──────── 0:02.4 │
│ TIMELINE              ────────────────●───────────────────────   [Expand]   │
└────────────────────────────────────────────────────────────────────────────┘
```

Panel roles:
- **Top bar:** current pack selector, compact asset counts, Reload and a diagnostics indicator. Avoid a large title banner.
- **Left Assets panel:** packs and discovered model/texture files. Use collapsible groups, not separate large cards. Selecting a geometry selects the model; selecting a PNG changes the texture.
- **Center viewport:** always the largest region. Target roughly 55–65% of workspace width when both side panels are visible.
- **Right inspector:** tabs `Animations`, `Rig`, and `Info`. Do not show the bone tree and complete animation list simultaneously by default. This prevents the right panel from becoming cluttered.
- **Bottom playback dock:** transport controls, loop, speed, current time and timeline. It can collapse to a slim transport row when the user wants a larger viewport.

### Viewport appearance

- Background: deep blue-charcoal, slightly lighter than the surrounding panels.
- Ground: subtle fading grid, not bright graph paper. The grid can be hidden.
- Lighting: soft neutral key/fill lighting so textures remain readable and colors are not tinted.
- Model: automatic centering and framing using geometry bounds; preserve model proportions and do not stretch to fit.
- Selection: mint/teal outline or subtle highlight; warning colors are reserved for diagnostics.
- Axes: small optional XYZ gizmo in one corner.
- Default view shows the textured model, not the bone overlay. Bone names, pivots, axes and wireframe are opt-in overlays.
- Include `Frame Model` and `Reset Camera` as distinct actions: one fits bounds, the other returns to the default angle/distance.
- Avoid a large watermark, decorative background image, unnecessary particles or animated UI transitions.

### Right inspector tabs

**Animations**
- Search field at the top.
- Simple vertically scrolling rows, with selected row highlighted and currently playing clip marked by a small play indicator.
- If more than one animation JSON exists, group clips by source filename; groups can collapse.
- Show clip duration and loop metadata in a compact detail area beneath the list.
- Keep unsupported-channel warnings attached to the specific clip.

**Rig**
- Expandable bone hierarchy with indentation and clear parent/child structure.
- Selecting a bone highlights it in the viewport and displays its name, parent, pivot and bind/default transform.
- Initially read-only. Do not turn the viewer into a rig editor in the first release.
- Controls for showing bone names and pivots live here or in a compact viewport overlay menu.

**Info**
- Selected pack, geometry file, texture file, animation source file, detected format and texture resolution.
- Validation warnings and errors grouped by filename, with a readable reason and location when the parser can provide one.
- A warning about one animation must not make the whole pack unusable.

### Timeline refinement

The bottom timeline has two levels:
1. **Basic dock (MVP):** one scrubber with current time/total duration, transport, loop and speed.
2. **Expanded timeline (post-MVP):** collapsible bone/channel lanes with keyframe markers. The playhead stays synchronized with the basic scrubber.

Do not present fake keyframe markers if the source format has no keyframes at those locations. Use the true channel key times and show the selected clip's full authored duration.

Playback controls:
- Space: play/pause while the Model Lab screen has focus.
- Left/Right: step one preview frame backward/forward.
- Home: return to time zero.
- These shortcuts must be disabled while typing in a text field and must not leak into normal world controls.

Scrubbing pauses playback while the mouse is held. Release leaves the clip at the chosen time; playback restarts only when Play is pressed. `Reset Pose` returns all bones to their clean base transforms and is different from moving the playhead to zero.

### Two viewing modes

- **Workspace mode (default):** asset browser, viewport, inspector and basic playback dock visible.
- **Focus mode:** collapses both side panels and the expanded timeline, leaving a large viewport and small transport overlay. It changes layout only; it does not change model state, animation time or selected assets.

Do not add multiple separate screens for routine selection. Model, texture and clip switching should happen directly in the workspace.

### Responsive behavior

- Respect Minecraft GUI scale; use relative panel sizing with sensible minimum widths rather than assuming one fixed pixel resolution.
- When the window is narrow, the asset and inspector panels become openable side drawers/tabs. The viewport remains central and usable.
- At short window heights, collapse the expanded timeline first; retain visible Play/Pause and time display.
- Do not reduce font size to solve layout pressure. Hide secondary information before making labels unreadable.
- Make panel resizing a later convenience, not a blocker for the first usable build.

### Empty, loading and error states

**No packs:** show a small neutral panel with the exact `config/model_animation_lab/packs/` path, the required folder structure and a `Copy Path` action. Include a `Reload` action. Do not show a fake example model.

**Pack found, no model:** list valid textures and animation files, but explain that no supported geometry JSON was found.

**Model found, no texture:** show the model using a clearly labelled neutral fallback material and report the missing texture. Never silently present a blank viewport.

**Model found, no animations:** allow static preview and report that no animation clips were detected.

**Loading:** show a small progress/status line and keep the previous successfully loaded preview visible until the new pack is validated and ready.

**Errors:** use amber for warnings and red only for blocking errors. Do not fill the screen with stack traces; provide a details expander with file and parser location.

### Small interaction details

- Core controls have readable labels. Icons are used for familiar repeated actions, with tooltips.
- Use row selection, subtle separators and a single accent color. Avoid a card around every item.
- Double-clicking a pack or model must not trigger an accidental world spawn.
- Reload must be explicit and show whether files changed or whether parsing failed.
- Changing the texture must not reset camera or animation time.
- Changing the model resets incompatible bone/animation selection but should preserve camera orientation if the new model bounds allow it.
- Changing the pack resets its selected model, texture and clip to that pack's defaults.
- Add a small `Reset Pose` action to recover from a strange preview state.

### Visual scope guardrails

- No full-screen graph editor in MVP.
- No editing geometry or painting textures.
- No general-purpose file manager.
- No dozens of top-level tabs.
- No forced manifest/metadata file.
- No remote asset browser or internet dependency.
- No decorative mascot/logo animation or oversized splash screen.

The target is a practical in-game viewer that launches quickly, loads a model in a few clicks and stays out of the way while the user inspects animation.
