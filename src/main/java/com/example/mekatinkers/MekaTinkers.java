package com.example.mekatinkers;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Main entry point for MekaTinkers.
 *
 * Version 0.1.0 is a data-driven compatibility release: it adds Mekanism alloys
 * as Tinkers' Construct materials. New FE-powered combat modifiers are planned
 * for a later milestone and are intentionally not advertised as implemented.
 */
@Mod(MekaTinkers.MOD_ID)
public final class MekaTinkers {
    public static final String MOD_ID = "mekatinkers";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MekaTinkers() {
        LOGGER.info("MekaTinkers compatibility data loaded. Ready to tinker with Mekanism alloys!");
    }
}
