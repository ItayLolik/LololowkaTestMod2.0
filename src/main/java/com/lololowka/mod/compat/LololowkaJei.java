package com.lololowka.mod.compat;

import com.lololowka.mod.LololowkaMod;
import com.lololowka.mod.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/** JEI support: crafting recipes show up automatically; this adds an info page for each item. */
@JeiPlugin
public class LololowkaJei implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, "jei_plugin");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addItemStackInfo(new ItemStack(ModItems.PERSIK.get()),
                Component.translatable("jei.lololowka.persik.info"));
        registration.addItemStackInfo(new ItemStack(ModItems.ADVENTURERS_SWORD.get()),
                Component.translatable("jei.lololowka.adventurers_sword.info"));
        registration.addItemStackInfo(List.of(
                new ItemStack(ModItems.UPGRADE_BOX_STONE.get()), new ItemStack(ModItems.UPGRADE_BOX_IRON.get()),
                new ItemStack(ModItems.UPGRADE_BOX_DIAMOND.get()), new ItemStack(ModItems.UPGRADE_BOX_NETHERITE.get()),
                new ItemStack(ModItems.UPGRADE_BOX_MATERIYUM.get())),
                Component.translatable("jei.lololowka.upgrade_box.info"));
        registration.addItemStackInfo(new ItemStack(ModItems.MATERIYUM_INGOT.get()),
                Component.translatable("jei.lololowka.materiyum_ingot.info"));
        registration.addItemStackInfo(List.of(
                new ItemStack(ModItems.RUNE_STONE.get()), new ItemStack(ModItems.RUNE_DISPLAY.get()),
                new ItemStack(ModItems.RUNE_SEAL.get())),
                Component.translatable("jei.lololowka.rune.info"));
        registration.addItemStackInfo(new ItemStack(ModItems.PM_TOKEN.get()),
                Component.translatable("jei.lololowka.pm_token.info"));
    }
}
