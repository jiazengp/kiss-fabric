package com.kissmod;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.server.level.ServerPlayer;

final class KissSuggestions {
  static SuggestionProvider<CommandSourceStack> otherPlayers() {
    ServerOnlyCustomSuggestion suggestion =
        (server, context, builder) -> {
          if (!(context.getSource().entity() instanceof ServerPlayer sourcePlayer)
              || !KissCommand.isCommandAvailable(sourcePlayer)) {
            return builder.buildFuture();
          }
          for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (!KissUtils.isSamePlayer(sourcePlayer, player)) {
              builder.suggest(player.getScoreboardName());
            }
          }
          return builder.buildFuture();
        };
    return suggestion.toBrigadier();
  }

  private KissSuggestions() {}
}
