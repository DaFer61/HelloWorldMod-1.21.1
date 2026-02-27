package net.dafer61.helloworldmod.item;

import net.dafer61.helloworldmod.HelloworldMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HelloworldMod.MOD_ID);

    public static final DeferredItem<Item> KAKA = ITEMS.register("kaka",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
