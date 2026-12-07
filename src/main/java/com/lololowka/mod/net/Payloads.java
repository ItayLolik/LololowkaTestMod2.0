package com.lololowka.mod.net;

import com.lololowka.mod.LololowkaMod;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public class Payloads {
    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, path);
    }

    /** Server -> client: current PM, shop tier, and how much was just gained (0 = no popup). */
    public record Sync(int pm, int tier, int gained) implements CustomPacketPayload {
        public static final Type<Sync> TYPE = new Type<>(id("sync"));
        public static final StreamCodec<ByteBuf, Sync> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Sync::pm,
                ByteBufCodecs.VAR_INT, Sync::tier,
                ByteBufCodecs.VAR_INT, Sync::gained,
                Sync::new);
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    /** Server -> client: open Raya Prime's shop. */
    public record OpenShop() implements CustomPacketPayload {
        public static final OpenShop INSTANCE = new OpenShop();
        public static final Type<OpenShop> TYPE = new Type<>(id("open_shop"));
        public static final StreamCodec<ByteBuf, OpenShop> CODEC = StreamCodec.unit(INSTANCE);
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    /** Client -> server: buy catalog entry #index. */
    public record Buy(int index) implements CustomPacketPayload {
        public static final Type<Buy> TYPE = new Type<>(id("buy"));
        public static final StreamCodec<ByteBuf, Buy> CODEC = ByteBufCodecs.VAR_INT.map(Buy::new, Buy::index);
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    /** Client -> server: upgrade shop tier. */
    public record Upgrade() implements CustomPacketPayload {
        public static final Upgrade INSTANCE = new Upgrade();
        public static final Type<Upgrade> TYPE = new Type<>(id("upgrade"));
        public static final StreamCodec<ByteBuf, Upgrade> CODEC = StreamCodec.unit(INSTANCE);
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }
}
