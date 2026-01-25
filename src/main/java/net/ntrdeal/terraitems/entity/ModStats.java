package net.ntrdeal.terraitems.entity;

import com.hypixel.hytale.assetstore.map.IndexedLookupTableAssetMap;
import com.hypixel.hytale.server.core.modules.entitystats.asset.EntityStatType;

public class ModStats {
    private static int BRIGHTNESS;

    public static int brightness() {
        return BRIGHTNESS;
    }

    public static void update() {
        IndexedLookupTableAssetMap<String, EntityStatType> assetMap = EntityStatType.getAssetMap();
        BRIGHTNESS = assetMap.getIndex("Brightness");
    }
}
