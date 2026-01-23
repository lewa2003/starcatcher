# Fabric Port - Status

## Summary
Port from NeoForge to Fabric for Minecraft 1.21.x using Mojang mappings (Mojmap). **BUILD SUCCESSFUL** - all compilation errors resolved.

## Build Status
- Compiles cleanly with `./gradlew build`
- 0 compilation errors
- Deprecation and unchecked warnings present (non-blocking)

## Key API Migrations Applied

### Registry System
- `DeferredHolder.get()` pattern removed - direct registry objects used
- `Registries.*` (ResourceKeys) vs `BuiltInRegistries.*` (Registry instances) properly distinguished
- `Registry.getId()` -> `Registry.getKey()` (returns ResourceLocation, not int)
- `ResourceLocation.of()` -> `ResourceLocation.fromNamespaceAndPath()`
- `TagKey.of(RegistryKeys.*)` -> `TagKey.create(Registries.*)`
- Custom registry via `FabricRegistryBuilder`

### Data Components (1.21.x)
- `DataComponentType.Builder.codec()` -> `.persistent()`
- `ItemStack.contains()` -> `.has()`
- `Item.Settings` -> `Item.Properties` (Mojmap)
- `.maxCount()` -> `.stacksTo()`, `.fireproof()` -> `.fireResistant()`

### Data Attachments -> Cardinal Components
- NeoForge `entity.getData()`/`player.syncData()` replaced with `ModDataAttachments` facade
- Facade delegates to Cardinal Components API internally
- `FishingBobComponent`, `FishingGuideComponent`, `TackleSkinComponent` via CCA

### Networking
- NeoForge channel-based networking -> Fabric `ClientPlayNetworking`/`ServerPlayNetworking`
- `StreamCodec` type variance handled (ByteBuf vs RegistryFriendlyByteBuf)
- `ByteBufCodecs.STRING` -> `.STRING_UTF8`, `.INTEGER` -> `.INT`
- `UUIDUtil.PACKET_CODEC` -> `.STREAM_CODEC`

### Rendering & GUI
- `MinecraftClient` -> `Minecraft`, `MutableText` -> `MutableComponent`
- `getMinecraft()` -> `this.minecraft` (Screen subclasses)
- Inner widget classes use `Minecraft.getInstance()`
- `HandledScreens` -> `MenuScreens`
- `renderTooltip()` -> `renderComponentTooltip()`
- Particle `.Factory` -> `.Provider`
- HUD render callbacks: added `DeltaTracker` parameter

### Entity & World
- `level.isClientSide` (fixed typo `isClientSideSide`)
- `level.spawnEntity()` -> `.addFreshEntity()`
- `player.getStackInHand()` -> `.getItemInHand()`
- `player.addExperience()` -> `.giveExperiencePoints()`
- `player.swingHand()` -> `.swing()`
- `ItemStack.isOf()` -> `.is()`, `.decrement()` -> `.shrink()`
- `player.openMenu(provider, pos)` -> `player.openMenu(provider)`

### Recipes & Ingredients
- `Ingredient.ofItems()`/`.ofStacks()` -> `Ingredient.of()`
- `Ingredient.fromTag()` -> `Ingredient.of(TagKey)`
- `RecipeManager.listAllOfType()` -> `.getAllRecipesFor()`
- `getCraftingRemainingItem()` -> `getRecipeRemainder()`

### KeyMapping
- `.wasPressed()` -> `.consumeClick()`
- `.isActiveAndMatches(key)` -> `.matches(key.getValue(), 0)`
- `.getKey().getValue()` comparisons -> `.matches(key, scanCode)`

### Sound Events
- `BLOCK_COMPARATOR_CLICK` -> `COMPARATOR_CLICK`
- `BLOCK_COMPOSTER_EMPTY` -> `COMPOSTER_EMPTY`

### Misc
- `Component.formatted()` -> `.withStyle()`
- `I18n.hasTranslation()` -> `I18n.exists()`
- `id.toTranslationKey()` -> `id.toLanguageKey()`
- `value.asString()` -> `.getSerializedName()`
- `Vec3.ofBottomCenter()` -> `.atBottomCenterOf()`
- `ItemEntity.setPickupDelay()` -> `.setPickUpDelay()`
- `MinecraftServer.getOverworld()` -> `.overworld()`
- `SavedData.Factory` - 3-arg constructor (added null DataFixTypes)
- `ResourceCondition.CODEC.encodeStart()` for Fabric load conditions
- `EditBox.setTextShadow()` removed (not in Mojmap 1.21.x)
- `Holder.getKey()` -> `Holder.unwrapKey()`
- NBT Tag constants: `Tag.LIST_TYPE` -> `Tag.TAG_LIST`, `Tag.COMPOUND_TYPE` -> `Tag.TAG_COMPOUND`

### Fish Registration System
- `FishingPropertiesRegistry` methods accept both `Item` and `Holder<Item>`
- 39 convenience overloads added that wrap `Item` via `U.holderItem()`
- `Registries.ITEM.getEntry()` -> `U.holderItem()`
- `Registries.ITEM.getId()` -> `BuiltInRegistries.ITEM.getKey()`
- `BiomeKeys.*` -> `Biomes.*` (Mojmap)
- `BiomeTags.*.id()` -> `.location()`

### Custom Registries
- `ModSweetSpotsBehaviour`, `ModCatchModifiers`, `ModMinigameModifiers`, `ModTackleSkins`
- Lambda double-wrapping fixed: `() -> Xxx::new` -> `Xxx::new`
- Direct registry access for lookups instead of `registryAccess().lookup()` pattern

## Utility Helpers Added
- `U.rl(String ns, String path)` - ResourceLocation creation helper
- `U.holderItem(Item)` - wraps Item in Holder<Item> via BuiltInRegistries
- `U.holderItem(String ns, String path)` - Holder from namespace+path
- `U.holderItem(Supplier<Item>)` - Holder from supplier
- `ModItems.getRodItems()`, `getGeneralItems()`, `getHookItems()`, etc. - item category helpers
- `Tooltips.decodeString()` - stub for tooltip decoding

## Next Steps
1. Test mod loading in-game
2. Verify data generation (`./gradlew runDatagen`)
3. Test fishing mechanics, minigame, and GUI screens
4. Test Cardinal Components data persistence (save/load)
5. Test multiplayer networking (packets)
6. Verify mod compatibility layer (EMI, seasons mods, etc.)
7. Check for runtime errors or missing resources/textures

## Files Modified (All Phases)
~150+ files modified across the codebase covering:
- All registry classes (ModItems, ModBlocks, ModEntities, ModSounds, etc.)
- All datagen providers
- All fishing property registrations (DGStarcatcherFishes, DGMinecraftFishes, compat files)
- GUI screens (FishingMinigameScreen, FishingGuideScreen, SettingsScreen, StandScreen, etc.)
- Entity classes (FishEntity, FishingBobEntity, BottleEntity)
- Item classes (all custom items)
- Event handlers (ModEvents, ModClientEvents)
- Networking payloads
- Tournament system
- Recipe classes
- Component/attachment system

## Notes
- Config system: `.save()` calls removed (Fabric config auto-saves)
- Cardinal Components replaces NeoForge data attachments
- ModDataAttachments acts as a facade maintaining API compatibility
- Fabric Loom 1.9.2 used for build
- Mojang mappings (not Yarn) used throughout
