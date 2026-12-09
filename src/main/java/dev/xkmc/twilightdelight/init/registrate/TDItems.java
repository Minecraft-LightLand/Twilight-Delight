package dev.xkmc.twilightdelight.init.registrate;

import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import dev.xkmc.l2library.base.L2Registrate;
import dev.xkmc.twilightdelight.content.item.FragileSnowflakeItem;
import dev.xkmc.twilightdelight.content.item.food.ReusableDrinkItem;
import dev.xkmc.twilightdelight.content.item.tool.*;
import dev.xkmc.twilightdelight.init.TwilightDelight;
import dev.xkmc.twilightdelight.init.data.TagRef;
import dev.xkmc.twilightdelight.init.registrate.delight.EffectSupplier;
import dev.xkmc.twilightdelight.init.registrate.delight.IFoodType;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.ItemLayerModelBuilder;
import net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class TDItems {

	public static final ItemEntry<FieryKnifeItem> FIERY_KNIFE;
	public static final ItemEntry<IronwoodKnifeItem> IRONWOOD_KNIFE;
	public static final ItemEntry<SteeleafKnifeItem> STEELEAF_KNIFE;
	public static final ItemEntry<KnightmetalKnifeItem> KNIGHTMETAL_KNIFE;
	public static final ItemEntry<IceKnifeItem> ICE_KNIFE;
	public static final ItemEntry<TeardropSwordItem> TEARDROP_SWORD;
	public static final ItemEntry<WroughtIronSwordItem> WROUGHT_IRON_SWORD;

	public static final ItemEntry<Item> WITCHCRAFT_BONE;
	public static final ItemEntry<Item> WITCHCRAFT_BONE_MEAL;
	public static final ItemEntry<ReusableDrinkItem> CHAOS_INK_DRINK;

	public static final ItemEntry<Item> ANTLER;
	public static final ItemEntry<AntlerBowItem> ANTLER_BOW;

	public static final ItemEntry<HelmetCrabClawItem> HELMET_CRAB_CLAW;
	public static final ItemEntry<Item> PHANTOM_BONE;

	public static final ItemEntry<FragileSnowflakeItem> FRAGILE_SNOWFLAKE;

	// WITCHCRAFT
	static {
		WITCHCRAFT_BONE = TwilightDelight.REGISTRATE.item("witchcraft_bone", Item::new)
				.defaultModel().lang("Witchcraft Bone").register();
		WITCHCRAFT_BONE_MEAL = TwilightDelight.REGISTRATE.item("witchcraft_bone_meal", Item::new)
				.defaultModel().lang("Witchcraft Bone Meal").register();
		CHAOS_INK_DRINK = TwilightDelight.REGISTRATE.item("chaos_ink_drink",
						p -> new ReusableDrinkItem(p, 2, 0.3f, List.of(
								new EffectSupplier(TDEffects.LICH_CHARGE, 3600, 0, 1))))
				.model((ctx, pvd) -> {
					for (int i = 1; i <= 3; i++) {
						pvd.getBuilder(ctx.getName() + "_stage" + i)
								.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("item/generated")))
								.texture("layer0", pvd.modLoc("item/" + ctx.getName() + "_stage" + i));
					}
					var base = pvd.getBuilder(ctx.getName())
							.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("item/generated")))
							.texture("layer0", pvd.modLoc("item/" + ctx.getName()));
					float[] thresholds = {0.25f, 0.5f, 0.75f};
					for (int i = 0; i < 3; i++) {
						base.override().predicate(new ResourceLocation(TwilightDelight.MODID, "sips"), thresholds[i])
								.model(new ModelFile.UncheckedModelFile(
										pvd.modLoc("item/" + ctx.getName() + "_stage" + (i + 1)))).end();
					}
				})
				.lang("Chaos Ink Drink").register();
	}

	// ANTLER
	static {
		ANTLER = TwilightDelight.REGISTRATE.item("antler", Item::new)
				.defaultModel().lang("Antler").register();
		ANTLER_BOW = TwilightDelight.REGISTRATE.item("antler_bow", AntlerBowItem::new)
				.properties(e -> e.durability(1384))
				.model(TDItems::bow).lang("Antler Bow").register();
	}

	// SNOW QUEEN
	static {
		FRAGILE_SNOWFLAKE = TwilightDelight.REGISTRATE.item("fragile_snowflake", FragileSnowflakeItem::new)
				.properties(p -> p.stacksTo(16))
				.defaultModel().lang("Fragile Snowflake").register();
	}

	// HELMET CRAB
	static {
		HELMET_CRAB_CLAW = TwilightDelight.REGISTRATE.item("helmet_crab_claw", HelmetCrabClawItem::new)
				.model((ctx, pvd) -> pvd.handheld(ctx))
				.tag(TagRef.TOOLS_KNIVES, TagRef.MOD_KNIFE).register();
		PHANTOM_BONE = TwilightDelight.REGISTRATE.item("phantom_bone", Item::new)
				.defaultModel().lang("Phantom Bone").register();
	}

	// KNIVES
	static {
		IRONWOOD_KNIFE = handheld("ironwood_knife", IronwoodKnifeItem::new).tag(TagRef.TOOLS_KNIVES, TagRef.MOD_KNIFE).transform(e -> e.tab(TDBlocks.TAB.getKey(), x -> e.getEntry().fillItemCategory(x))).register();
		STEELEAF_KNIFE = handheld("steeleaf_knife", SteeleafKnifeItem::new).tag(TagRef.TOOLS_KNIVES, TagRef.MOD_KNIFE).transform(e -> e.tab(TDBlocks.TAB.getKey(), x -> e.getEntry().fillItemCategory(x))).register();
		KNIGHTMETAL_KNIFE = handheld("knightmetal_knife", KnightmetalKnifeItem::new).lang("Knightly Knife").tag(TagRef.TOOLS_KNIVES, TagRef.MOD_KNIFE).register();

		FIERY_KNIFE = handheld("fiery_knife", FieryKnifeItem::new)
				.model((ctx, pvd) -> pvd.handheld(ctx).customLoader(ItemLayerModelBuilder::begin).emissive(15, 15, 0))
				.tag(TagRef.TOOLS_KNIVES, TagRef.MOD_KNIFE).register();
		ICE_KNIFE = TwilightDelight.REGISTRATE.item("ice_knife", IceKnifeItem::new)
				.model((ctx, pvd) -> pvd.getBuilder(ctx.getName())
						.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("minecraft:item/handheld")))
						.texture("layer0", pvd.modLoc("item/" + ctx.getName() + "_solid"))
						.texture("layer1", pvd.modLoc("item/" + ctx.getName() + "_clear")))
				.tag(TagRef.TOOLS_KNIVES, TagRef.MOD_KNIFE).register();
		TEARDROP_SWORD = handheld("teardrop_sword", TeardropSwordItem::new)
				.model((ctx, pvd) -> pvd.handheld(ctx).customLoader(ItemLayerModelBuilder::begin).emissive(15, 15, 0))
				.tag(ItemTags.SWORDS).register();
		WROUGHT_IRON_SWORD = TwilightDelight.REGISTRATE.item("wrought_iron_sword", WroughtIronSwordItem::new)
				.model((ctx, pvd) -> {
					var base = new ItemModelBuilder(null, pvd.existingFileHelper)
							.parent(new ModelFile.UncheckedModelFile(pvd.modLoc("item/wrought_iron_sword_base")));
					var gui = new ItemModelBuilder(null, pvd.existingFileHelper)
							.parent(new ModelFile.UncheckedModelFile(pvd.mcLoc("item/generated")))
							.texture("layer0", pvd.modLoc("item/wrought_iron_sword"));
					pvd.getBuilder(ctx.getName()).guiLight(BlockModel.GuiLight.FRONT)
							.customLoader(SeparateTransformsModelBuilder::begin)
							.base(base)
							.perspective(ItemDisplayContext.GUI, gui)
							.perspective(ItemDisplayContext.FIXED, gui)
							.perspective(ItemDisplayContext.GROUND, gui);
				})
				.tag(ItemTags.SWORDS).register();
	}

	public static ItemEntry<Item> simpleFood(IFoodType r, String name, int nutrition, float saturation, List<EffectSupplier> effects, TagKey<Item>... tags) {
		return food(name.toLowerCase(Locale.ROOT),
				p -> r.create(p.rarity(r.getRarity())),
				() -> simpleFood(r, nutrition, saturation, effects))
				.model(r::model).tag(tags).register();
	}

	/**
	 * Same as {@link #simpleFood}, but every tag entry it generates is written with
	 * {@code "required": false}. For food that only exists when an optional mod is loaded:
	 * the tag files are still shipped, and a required entry naming a missing registry key
	 * makes the whole tag fail to load.
	 */
	@SafeVarargs
	public static ItemEntry<Item> optionalFood(IFoodType r, String name, int nutrition, float saturation, List<EffectSupplier> effects, TagKey<Item>... tags) {
		var builder = food(name.toLowerCase(Locale.ROOT),
				p -> r.create(p.rarity(r.getRarity())),
				() -> simpleFood(r, nutrition, saturation, effects))
				.model(r::model);
		return optionalTags(builder, tags).register();
	}

	/**
	 * Writes {@code "required": false} tag entries for an entry that only exists when an
	 * optional mod is loaded. The NeoForge Registrate exposes this as {@code asOptional()};
	 * the Forge 1.20 Registrate has no equivalent, so emit the optional entries directly.
	 */
	@SafeVarargs
	public static <T extends Item> ItemBuilder<T, L2Registrate> optionalTags(ItemBuilder<T, L2Registrate> builder, TagKey<Item>... tags) {
		return builder.setData(ProviderType.ITEM_TAGS, (ctx, pvd) -> {
			for (TagKey<Item> tag : tags) {
				pvd.addTag(tag).addOptional(ctx.getId());
			}
		});
	}

	public static FoodProperties simpleFood(IFoodType r, int nutrition, float saturation, List<EffectSupplier> effects) {
		FoodProperties.Builder builder = new FoodProperties.Builder();
		builder = builder.nutrition(nutrition).saturationMod(saturation);
		builder = r.process(builder);
		for (var eff : effects) {
			builder = builder.effect(eff::get, eff.chance());
		}
		return builder.build();
	}

	private static <T extends Item> ItemBuilder<T, L2Registrate> food(String id, Function<Item.Properties, T> factory,
																	  Supplier<FoodProperties> food) {
		return TwilightDelight.REGISTRATE.item(id, p -> factory.apply(p.food(food.get()))).lang(toEnglishName(id));
	}

	private static final Set<String> SMALL_WORDS = Set.of("of", "the", "with");

	public static String toEnglishName(String internalName) {
		return Arrays.stream(internalName.toLowerCase(Locale.ROOT).split("_"))
				.map(e -> SMALL_WORDS.contains(e) ? e : StringUtils.capitalize(e))
				.collect(Collectors.joining(" "));
	}

	private static <T extends Item> ItemBuilder<T, L2Registrate> handheld(String id, NonNullFunction<Item.Properties, T> factory) {
		return TwilightDelight.REGISTRATE.item(id, factory).model((ctx, pvd) -> pvd.handheld(ctx));
	}

	/**
	 * Mirrors how Twilight Forest writes its own bow models: the idle bow plus one model per
	 * pull stage, all parented to the vanilla bow for the display transforms.
	 */
	private static <T extends Item> void bow(DataGenContext<Item, T> ctx, RegistrateItemModelProvider pvd) {
		for (int i = 0; i < 3; i++) {
			pvd.getBuilder(ctx.getName() + "_pulling_" + i)
					.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("minecraft:item/bow")))
					.texture("layer0", pvd.modLoc("item/" + ctx.getName() + "_pulling_" + i));
		}

		var base = pvd.getBuilder(ctx.getName())
				.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("minecraft:item/bow")))
				.texture("layer0", pvd.itemTexture(ctx));
		for (int i = 0; i < 3; i++) {
			var override = base.override().predicate(new ResourceLocation("minecraft:pulling"), 1.0f);
			if (i > 0) {
				override.predicate(new ResourceLocation("minecraft:pull"), i == 1 ? 0.65f : 0.9f);
			}
			override.model(new ModelFile.UncheckedModelFile(
					pvd.modLoc("item/" + ctx.getName() + "_pulling_" + i))).end();
		}
	}

	public static void register() {

	}

}
