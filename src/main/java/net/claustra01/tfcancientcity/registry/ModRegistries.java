package net.claustra01.tfcancientcity.registry;

import net.claustra01.tfcancientcity.TfcAncientCity;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModRegistries {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TfcAncientCity.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TfcAncientCity.MOD_ID);

    private ModRegistries() {
    }
}
