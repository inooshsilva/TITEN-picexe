package com.titanpickaxe;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(TitanPickaxeMod.MOD_ID)
public class TitanPickaxeMod {
    public static final String MOD_ID = "titanpickaxe";

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<Item> TITAN_PICKAXE =
            ITEMS.register("titan_pickaxe",
                    () -> new TitanPickaxeItem(Tiers.DIAMOND, 1, -2.8F,
                            new Item.Properties().stacksTo(1)));

    public TitanPickaxeMod() {
        ITEMS.register(net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus());
        MinecraftForge.EVENT_BUS.register(new TitanMiningHandler());
    }

    public static boolean isTitanPickaxe(ItemStack stack) {
        return stack.is(TITAN_PICKAXE.get());
    }
}
