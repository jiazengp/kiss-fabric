package com.kissmod;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;

final class KissSuggestions {
  static SuggestionProvider<CommandSourceStack> otherPlayers() {
    return (context, builder) -> {
      ServerPlayer sourcePlayer = context.getSource().getPlayer();
      if (sourcePlayer == null || !KissCommand.isCommandAvailable(sourcePlayer)) {
        return builder.buildFuture();
      }
      for (ServerPlayer player : context.getSource().getServer().getPlayerList().getPlayers()) {
        if (!KissUtils.isSamePlayer(sourcePlayer, player)) {
          builder.suggest(player.getScoreboardName());
        }
      }
      return builder.buildFuture();
    };
  }

  private KissSuggestions() {}
}
