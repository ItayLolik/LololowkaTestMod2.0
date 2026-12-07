package com.lololowka.mod.compat;

import com.lololowka.mod.LololowkaMod;
import com.lololowka.mod.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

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
    }
}
