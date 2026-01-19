package com.smanzana.nostrumaetheria.loot;

import javax.annotation.Nonnull;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.registries.ForgeRegistries;

public class AddItemMod extends LootModifier {
	
	private final Item addItem;
	private final float chance;
	private final int min;
	private final int max;
	
	private final float chancePerLoot;
	private final int countPerLoot;
	
	public AddItemMod(LootItemCondition[] conditionsIn, Item addItem, float chance, int min, int max, float chancePerLoot,
			int countPerLoot) {
		super(conditionsIn);
		this.addItem = addItem;
		this.chance = chance;
		this.min = min;
		this.max = max;
		this.chancePerLoot = chancePerLoot;
		this.countPerLoot = countPerLoot;
	}
	
	@Override
	@Nonnull
	public ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
		final float rollChance = this.chance + Math.max(0f, context.getLootingModifier() * this.chancePerLoot);
		if (context.getRandom().nextFloat() < rollChance) {
			final int count = (max-min > 0 ? context.getRandom().nextInt(max-min) : 0)
					+ min
					+ Math.max(0, context.getLootingModifier() * this.countPerLoot);
			if (count > 0) {
				loot.add(new ItemStack(this.addItem, count));
			}
		}
		return loot;
	}

	@Override
	public Codec<? extends IGlobalLootModifier> codec() {
		return CODEC;
	}
	
	public static Codec<AddItemMod> CODEC = RecordCodecBuilder.create(inst -> LootModifier.codecStart(inst).and(
			inst.group(
				ForgeRegistries.ITEMS.getCodec().fieldOf("addItem").forGetter(m -> m.addItem),
				Codec.FLOAT.fieldOf("chance").forGetter(m -> m.chance),
				Codec.INT.fieldOf("min").forGetter(m -> m.min),
				Codec.INT.fieldOf("max").forGetter(m -> m.max),
				Codec.FLOAT.fieldOf("chancePerLoot").forGetter(m -> m.chancePerLoot),
				Codec.INT.fieldOf("countPerLoot").forGetter(m -> m.countPerLoot)
			)
		).apply(inst, AddItemMod::new)
	);
}
