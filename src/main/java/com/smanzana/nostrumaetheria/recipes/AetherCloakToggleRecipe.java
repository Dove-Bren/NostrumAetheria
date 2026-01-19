package com.smanzana.nostrumaetheria.recipes;

import javax.annotation.Nonnull;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.smanzana.nostrumaetheria.integration.curios.items.AetherCloakItem.ToggleUpgrades;

import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.common.crafting.CraftingHelper;

public final class AetherCloakToggleRecipe extends AetherCloakModificationRecipe {
	
	private final ToggleUpgrades upgradeType;

	public AetherCloakToggleRecipe(ResourceLocation id, String group, CraftingBookCategory category, @Nonnull ItemStack display, NonNullList<Ingredient> ingredients, ToggleUpgrades upgradeType) {
		super(id, group, category, display, ingredients, makeTransformFunc(upgradeType));
		this.upgradeType = upgradeType;
	}
	
	protected static TransformFuncs makeTransformFunc(ToggleUpgrades upgrade) {
		return new TransformFuncs() {
			@Override
			public boolean isAlreadySet(ItemStack cloak, NonNullList<ItemStack> extras) {
				return upgrade.getFunc().isSet(cloak);
			}

			@Override
			public ItemStack transform(ItemStack cloak, NonNullList<ItemStack> extras) {
				// Don't have to care about extras and can just toggle.
				cloak = cloak.copy();
				upgrade.getFunc().toggle(cloak);
				return cloak;
			}
		};
	}
	
	public ToggleUpgrades getUpgradeType() {
		return this.upgradeType;
	}
	
	@Override
	public RecipeSerializer<AetherCloakToggleRecipe> getSerializer() {
		return AetheriaCrafting.aetherCloakToggleSerializer.get();
	}
	
	public static class Serializer implements RecipeSerializer<AetherCloakToggleRecipe> {
		
		public static final String ID = "aether_cloak_toggle";
		
		@Override
		public AetherCloakToggleRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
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
			
			ToggleUpgrades upgrade = null;
			try {
				upgrade = ToggleUpgrades.valueOf(toggleKey.toUpperCase());
			} catch (Exception e) {
				throw new JsonParseException("Could not find Toggleable upgrade with key [" + toggleKey + "]");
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
			
			return new AetherCloakToggleRecipe(recipeId, group, category, displayStack, ingredients, upgrade);
		}

		@Override
		public AetherCloakToggleRecipe fromNetwork(ResourceLocation recipeId,
				FriendlyByteBuf buffer) {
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
			ToggleUpgrades upgrade = buffer.readEnum(ToggleUpgrades.class);
			
			return new AetherCloakToggleRecipe(recipeId, group, craftingbookcategory, result, ingredients, upgrade);
		}

		@Override
		public void toNetwork(FriendlyByteBuf buffer, AetherCloakToggleRecipe recipe) {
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
	
