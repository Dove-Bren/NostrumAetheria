package com.smanzana.nostrumaetheria.recipes;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.smanzana.nostrumaetheria.NostrumAetheria;
import com.smanzana.nostrumaetheria.integration.curios.items.AetherCloakItem.ColorUpgrades;

import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.common.crafting.CraftingHelper;

public class AetherCloakColorRecipe extends AetherCloakModificationRecipe {
	
	private final ColorUpgrades upgradeType;
	
	public AetherCloakColorRecipe(ResourceLocation id, String group, CraftingBookCategory category, @Nonnull ItemStack display, NonNullList<Ingredient> ingredients, ColorUpgrades upgradeType) {
		super(id, group, category, display, ingredients, makeTransformFunc(upgradeType));
		this.upgradeType = upgradeType;
	}
	
	public ColorUpgrades getUpgradeType() {
		return this.upgradeType;
	}
	
	protected static TransformFuncs makeTransformFunc(ColorUpgrades upgradeType) {
		return new TransformFuncs() {
			@Override
			public boolean isAlreadySet(ItemStack cloak, NonNullList<ItemStack> extras) {
				DyeColor color = findColor(extras);
				return color == null || upgradeType.getFunc().isSet(cloak, color);
			}

			@Override
			public ItemStack transform(ItemStack cloak, NonNullList<ItemStack> extras) {
				DyeColor color = findColor(extras);
				
				if (color == null) {
					NostrumAetheria.logger.error("Asked to change color on Aether Cloak with no consistent color ingredients!");
					color = DyeColor.RED;
				}
				
				cloak = cloak.copy();
				upgradeType.getFunc().set(cloak, color);
				return cloak;
			}
			
		};
	}
	
	/**
	 * Searches the passed in stacks for a consistent color.
	 * If multiple items with color are present, returns null.
	 * If no items with color are present, also returns null.
	 * @param items
	 * @return
	 */
	protected static @Nullable DyeColor findColor(NonNullList<ItemStack> items) {
		@Nullable DyeColor color = null;
		
		for (ItemStack item : items) {
			DyeColor indColor = findColor(item);
			if (indColor != null) {
				if (color == null) {
					color = indColor;
				} else if (color != indColor) {
					color = null;
					break;
				}
			}
		}
		
		return color;
	}
	
	protected static @Nullable DyeColor findColor(@Nonnull ItemStack stack) {
		@Nullable DyeColor color = null;
		
		if (!stack.isEmpty()) {
			if (stack.getItem() instanceof DyeItem) {
				color = ((DyeItem) stack.getItem()).getDyeColor();
			} // else if...
		}
		
		return color;
	}
	
	@Override
	public RecipeSerializer<?> getSerializer() {
		return AetheriaCrafting.aetherCloakColorSerializer.get();
	}
	
	public static class Serializer implements RecipeSerializer<AetherCloakColorRecipe> {
		
		public static final String ID = "aether_cloak_color";
		
		@Override
		public AetherCloakColorRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
			if (GsonHelper.isValidNode(json, "result")) {
				throw new JsonParseException("AetherCloak recipe cannot specify a result");
			}
			
			String group = GsonHelper.getAsString(json, "group", "");

			NonNullList<Ingredient> ingredients = NonNullList.create();
			for (JsonElement ele : GsonHelper.getAsJsonArray(json, "ingredients")) {
				ingredients.add(Ingredient.fromJson(ele));
			}

			if (ingredients.isEmpty()) {
				throw new JsonParseException("No ingredients for aether cloak recipe");
			}
			
			String toggleKey = GsonHelper.getAsString(json, "key", "");
			if (toggleKey.isEmpty()) {
				throw new JsonParseException("Must provide a 'key' field");
			}
			
			ColorUpgrades upgrade = null;
			try {
				upgrade = ColorUpgrades.valueOf(toggleKey.toUpperCase());
			} catch (Exception e) {
				throw new JsonParseException("Could not find Color upgrade with key [" + toggleKey + "]");
			}
			
			ItemStack displayStack = CraftingHelper.getItemStack(GsonHelper.getAsJsonObject(json, "display"), true);
			if (displayStack == null || displayStack.isEmpty()) {
				throw new JsonParseException("\"display\" section is required and must be a valid itemstack (not ingredient)");
			}
			
			final CraftingBookCategory category;
			final String categoryRaw = GsonHelper.isStringValue(json, "category") ? GsonHelper.getAsString(json, "category") : null;
			if (categoryRaw != null && !categoryRaw.isEmpty()) {
				try {
					category = CraftingBookCategory.valueOf(categoryRaw.toUpperCase());
				} catch (Exception e) {
					throw new JsonParseException("\"category\" section is required and must be a valid recipe category");
				}
			} else {
				category = CraftingBookCategory.MISC;
			}
			
			return new AetherCloakColorRecipe(recipeId, group, category, displayStack, ingredients, upgrade);
		}

		@Override
		public AetherCloakColorRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
			// Copying shapeless recipe for first part
			String group = buffer.readUtf();
			CraftingBookCategory craftingbookcategory = buffer.readEnum(CraftingBookCategory.class);
			int numIngredients = buffer.readVarInt();
			NonNullList<Ingredient> ingredients = NonNullList.withSize(numIngredients, Ingredient.EMPTY);
			
			for (int i = 0; i < numIngredients; i++) {
				ingredients.set(i, Ingredient.fromNetwork(buffer));
			}
			
			ItemStack result = buffer.readItem();
			
			// Also read toggle func key
			ColorUpgrades upgrade = buffer.readEnum(ColorUpgrades.class);
			
			return new AetherCloakColorRecipe(recipeId, group, craftingbookcategory, result, ingredients, upgrade);
		}

		@Override
		public void toNetwork(FriendlyByteBuf buffer, AetherCloakColorRecipe recipe) {
			buffer.writeUtf(recipe.getGroup());
			buffer.writeEnum(recipe.category());
			buffer.writeVarInt(recipe.getIngredients().size());
			
			for (var ingredient : recipe.getIngredients()) {
				ingredient.toNetwork(buffer);
			}
			buffer.writeItem(recipe.displayStack);
			
			buffer.writeEnum(recipe.getUpgradeType());
		}
	}
}


