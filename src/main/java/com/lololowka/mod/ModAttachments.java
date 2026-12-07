package com.lololowka.mod;

import com.mojang.serialization.Codec;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

/** Per-player saved data: PM balance and shop tier. */
public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, LololowkaMod.MODID);

    public static final Supplier<AttachmentType<Integer>> PM = ATTACHMENTS.register("pm",
            () -> AttachmentType.builder(() -> 0).serialize(Codec.INT).copyOnDeath().build());

    public static final Supplier<AttachmentType<Integer>> SHOP_TIER = ATTACHMENTS.register("shop_tier",
            () -> AttachmentType.builder(() -> 1).serialize(Codec.INT).copyOnDeath().build());
}
