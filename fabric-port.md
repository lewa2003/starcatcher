# Fabric Port - Remaining Issues

## Summary
Port from NeoForge to Fabric for Minecraft 1.21.x. Many fixes applied, ~30-40 errors remaining.

## Completed Fixes
- DeferredHolder `.get()` pattern removed from most ModItems references
- `MinecraftClient` -> `Minecraft` (Yarn to Mojmap)
- `World` -> `Level`, `DynamicRegistryManager` -> `RegistryAccess`
- `ResourceLocation.of()` -> `ResourceLocation.fromNamespaceAndPath()`
- `Holder<Item>` wrapping with `U.holderItem()` for registry defaults
- `ByteBufCodecs.fromCodec()` StreamCodec type parameters (ByteBuf instead of FriendlyByteBuf)
- `Registry.getId()` -> `Registry.getKey()` for ResourceLocation
- `RecipeManager.listAllOfType()` -> `getAllRecipesFor()`
- `Ingredient.ofItems()` -> `Ingredient.of()`
- `Ingredient.fromTag()` -> `Ingredient.of(TagKey)`
- `Ingredient.getMatchingStacks()` -> `Ingredient.getItems()`
- DataGen tag providers: `configure()` -> `addTags()`
- Custom registry command argument helper `getKey()` method added in ModCommands
- `SimpleCriterionTrigger.create()` -> `createCriterion()`
- KeyMapping: `.matchesKey()` -> `.matches()`, `.getCode()` -> `.getValue()`

## Remaining Errors

### 1. KeyMapping API (multiple files)
```java
// FishingGuideScreen.java:220
.isActiveAndMatches(key) -> .matches(key.getValue(), 0)

// ModClientEvents.java:66
.wasPressed() -> .consumeClick()
```

### 2. SoundEvents (FishingMinigameScreen.java:514)
```java
SoundEvents.BLOCK_COMPARATOR_CLICK -> SoundEvents.COMPARATOR_CLICK
```

### 3. Screen Override Methods (FishingMinigameScreen.java:606,678, SettingsScreen.java:456,597)
Methods marked `@Override` but don't override - check method signatures or remove @Override

### 4. Ingredient.ofStacks() (StarcatcherEmiRecipe.java:92)
```java
Ingredient.ofStacks(is) -> Ingredient.of(is)
```

### 5. DeferredHolder .get() Still Present
```java
ModRecipes.FISHING_ROD_SMITHING.get() -> ModRecipes.FISHING_ROD_SMITHING  // line 111
ModBlocks.STAND.get() -> ModBlocks.STAND  // FishingGuideScreen:2065
ModBlocks.TROPHY_GOLD.get() -> ModBlocks.TROPHY_GOLD  // FishingGuideScreen:2066
```

### 6. GuiGraphics.renderTooltip (SettingsScreen.java:210)
```java
// List<Component> not accepted directly:
context.renderTooltip(font, comp.stream().map(Component::getVisualOrderText).toList(), x, y)
```

### 7. Config .save() Calls - Remove or implement differently
```java
Config.UNIT.save();      // SettingsScreen:401, 409
Config.HIT_DELAY.save(); // SettingsScreen:460
Config.SORT.save();      // FishingGuideScreen:369
```

### 8. Screen.getMinecraft() (FishingGuideScreen.java:1110)
```java
getMinecraft() -> this.minecraft
```

### 9. ResourceConditions API (FishingPropertiesProvider.java:77)
```java
ResourceConditions.serializeConditionsToJson(obj, condition)
// Check Fabric API for correct method
```

### 10. Missing ModItems Helper Methods (ModItemModelProvider.java, ModItemsTagProvider.java)
Need to add these methods to ModItems.java:
- `getGeneralItems()`
- `getHookItems()`
- `getBaitItems()`
- `getTemplateItems()`
- `getRodItems()`
- `getBobberItems()`
- `getFishItems()`

### 11. ModClientEvents.java Issues
```java
I18n.hasTranslation(key) -> I18n.exists(key)
id.toTranslationKey() -> id.toLanguageKey()
fp.rarity().getFormatting() -> fp.rarity().getStyle()
value.asString() -> value.getSerializedName()
```

## Files Needing Work
1. **FishingMinigameScreen.java** - SoundEvents, @Override methods
2. **SettingsScreen.java** - Config saves, renderTooltip, @Override
3. **FishingGuideScreen.java** - KeyMapping, Config, ModBlocks.get(), getMinecraft()
4. **ModClientEvents.java** - KeyMapping, I18n, ResourceLocation, Rarity methods
5. **ModItemModelProvider.java** - Missing helper methods, register() API
6. **ModItemsTagProvider.java** - Missing helper methods
7. **FishingPropertiesProvider.java** - ResourceConditions API
8. **StarcatcherEmiRecipe.java** - Ingredient.ofStacks()
9. **FishingRodSmithingRecipe.java** - ModRecipes.get()

## Quick Global Replacements Needed
```java
.wasPressed() -> .consumeClick()
.isActiveAndMatches( -> .matches(
I18n.hasTranslation( -> I18n.exists(
.toTranslationKey() -> .toLanguageKey()
.asString() -> .getSerializedName()
```

## Notes
- Config system needs review - NeoForge config API differs from Fabric
- Some @Override annotations may need removal if parent methods changed
- ModItems helper methods need implementation (return List<Item> for each category)
