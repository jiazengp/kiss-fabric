package com.kissmod.config;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;

public final class NeoForgeConfigRegistration {
  public static void register(ModContainer container) {
    container.registerConfig(ModConfig.Type.SERVER, NeoForgeKissConfig.SPEC);
  }

  private NeoForgeConfigRegistration() {}
}
