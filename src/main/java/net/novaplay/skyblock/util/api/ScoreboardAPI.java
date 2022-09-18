/*
 * Copyright 2024 Ragnok123
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package net.novaplay.skyblock.util.api;

import cn.nukkit.Player;
import cn.nukkit.utils.TextFormat;
import lombok.RequiredArgsConstructor;
import net.novaplay.core.NovaCore;
import net.novaplay.skyblock.game.GameHolder;
import net.novaplay.skyblock.game.date.GameCalender;
import net.novaplay.skyblock.game.effect.Effect;
import net.novaplay.skyblock.game.location.GameLocation;
import net.novaplay.skyblock.game.player.SkyBlockPlayer;
import net.novaplay.skyblock.util.Utils;
//import net.novaplay.skyblock.util.scoreboard.DisplaySlot;
//import net.novaplay.skyblock.util.scoreboard.Scoreboard;
import net.novaplay.skyblock.util.tool.AnimationTool;
import ru.ragnok123.gtscoreboard.GTScoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.Criteria;
import ru.ragnok123.gtscoreboard.scoreboard.Scoreboard;
import ru.ragnok123.gtscoreboard.scoreboard.ScoreboardObjective;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ScoreboardAPI {

    //private static final Map<Player, PlayerScoreboardData> SCOREBOARD_MAP = new HashMap<>();
    private static final List<String> TITLE_ANIMATIONS = AnimationTool.animateText("SKYBLOCK");
    
    public static void sendScoreboard(Player p) {
    	SkyBlockPlayer skyBlockPlayer = GameHolder.getPlayer(p);
    	
    	Scoreboard scoreboard = new Scoreboard();
    	ScoreboardObjective obj = scoreboard.registerNewObjective("skyblock", Criteria.DUMMY);
    	obj.setDisplayName(TextFormat.YELLOW + "§lSKYBLOCK");
    	obj.registerScore("8", TextFormat.WHITE + "Loading...", 8);
    	obj.registerScore("7", "   ", 7);
    	obj.registerScore("6", TextFormat.WHITE + "Loading...", 6);
    	obj.registerScore("5", TextFormat.GRAY + "Loading...", 5);
    	obj.registerScore("4", TextFormat.GRAY + ">> Loading...", 4);
    	obj.registerScore("3", "  ", 3);
    	obj.registerScore("2", TextFormat.WHITE + "Emeralds: " + TextFormat.GOLD + "Loading", 2);
    	obj.registerScore("1", " ", 1);
    	obj.registerScore("0", NovaCore.webScore, 0);
    	scoreboard.addUpdater(b -> {
    		obj.setScoreText("8", " " + TextFormat.GRAY + Utils.currentDate() + " " + TextFormat.DARK_GRAY + GameHolder.getGameServer().getDisplayId() + " ");
    		obj.setScoreText("6", TextFormat.WHITE + GameCalender.getCurrentDate());
    		obj.setScoreText("5", TextFormat.GRAY + GameCalender.getCurrentTime());
    		obj.setScoreText("4", TextFormat.GRAY + ">>" + TextFormat.RESET + TextFormat.GOLD+ GameLocation.findNearest(p).getDisplayName());
    		obj.setScoreText("2", TextFormat.WHITE + "Emeralds: " + TextFormat.GOLD + Utils.formatNumber(MoneyAPI.getCoins(p.getUniqueId())));
    	});
    	
    	GTScoreboard.sendScoreboard(p, scoreboard);
    }

    public static void update(Player player) {
        /*if(!SCOREBOARD_MAP.containsKey(player)) {
            final Scoreboard sidebarScoreboard = new Scoreboard(" Loading... ", "skyblock:sidebar");
            sidebarScoreboard.addLine(0, " §fLoading...");
            sidebarScoreboard.addLine(1, " ");
            sidebarScoreboard.addLine(2, "  §fLoading... ");
            sidebarScoreboard.addLine(3, "  §7Loading... ");
            sidebarScoreboard.addLine(4, "  §7» §fLoading... ");
            sidebarScoreboard.addLine(5, " §r ");
            sidebarScoreboard.addLine(6, " §fCoins: §6Loading... ");
            sidebarScoreboard.addLine(7, " §r§r ");
            sidebarScoreboard.addLine(8, " §r§emc.nova-play.net ");
            sidebarScoreboard.addPlayer(player);

            final Scoreboard activeEffects = new Scoreboard("§a§lActive Effects", "skyblock:active-effects");
            activeEffects.setDisplaySlot(DisplaySlot.LIST);
            activeEffects.addLine(0, "§fLoading...");
            activeEffects.addPlayer(player);

            SCOREBOARD_MAP.put(player, new PlayerScoreboardData(sidebarScoreboard, activeEffects));
        }

        final SkyBlockPlayer skyBlockPlayer = GameHolder.getPlayer(player);

        final PlayerScoreboardData scoreboardData = SCOREBOARD_MAP.get(player);
        updateLine(scoreboardData.sidebarScoreboard, 0, " §7" + Utils.currentDate() + " §8" + GameHolder.getGameServer().getDisplayId() + " ");
        updateLine(scoreboardData.sidebarScoreboard, 2, "  §f" + GameCalender.getCurrentDate() + " ");
        updateLine(scoreboardData.sidebarScoreboard, 3, "  §7" + GameCalender.getCurrentTime() + " ");
        updateLine(scoreboardData.sidebarScoreboard, 4, "  §7» §r§f" + GameLocation.findNearest(player).getDisplayName());
        updateLine(scoreboardData.sidebarScoreboard, 6, " §fCoins: §6" + Utils.formatNumber(MoneyAPI.getCoins(player.getUniqueId())) + " ");

        updateLine(scoreboardData.activeEffects, 0, "§7You have §e" + Utils.formatNumber(skyBlockPlayer.getEffects().size()) + " §r§7 active effects.");

        final List<Effect> effects = skyBlockPlayer.getEffects().getActive().stream().sorted(Comparator.comparingInt(Effect::getDurationTicks)).collect(Collectors.toList());
        if(effects.size() > 0) {
            for(int i = 0; i < effects.size(); i++) {
                final Effect effect = effects.get(i);

                updateLine(scoreboardData.activeEffects, i + 1, effect.getType().getColorCode() + effect.getType().getDisplayName() + " " + Utils.toRoman(effect.getAmplifier()) + " §r§f" + Utils.toTimeWithTicks(effect.getDurationTicks()));
            }
        } else {
            for(int i = 1; i < 15; i++) {
                final String line = scoreboardData.activeEffects.getLine(i);
                if(line == null) break;
                scoreboardData.activeEffects.removeLine(i);
            }
        }

        scoreboardData.sidebarScoreboard.setDisplayName("§l" + TITLE_ANIMATIONS.get(scoreboardData.animationIndex++ % TITLE_ANIMATIONS.size()));
    */}

    private static void updateLine(Scoreboard scoreboard, int score, String line) {
        //final String oldLine = scoreboard.getLine(score);
        //if(oldLine == null || !oldLine.equalsIgnoreCase(line))
        //    scoreboard.addLine(score, line);
    }
/*
    @RequiredArgsConstructor
    private static class PlayerScoreboardData {

        private final Scoreboard sidebarScoreboard;
        private final Scoreboard activeEffects;
        private int animationIndex = 0;

    }
*/
}
