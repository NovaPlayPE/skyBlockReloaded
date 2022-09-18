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

package net.novaplay.skyblock.game.pet.ability;

import net.novaplay.skyblock.game.booster.StatsBooster;
import net.novaplay.skyblock.game.pet.IPetAbility;
import net.novaplay.skyblock.game.pet.PetData;
import net.novaplay.skyblock.game.stats.GameStats;
import net.novaplay.skyblock.util.Utils;

public class SuperiorPetAbility implements IPetAbility {

    @Override
    public String getDisplayName() {
        return "Superior";
    }

    @Override
    public String getDescription(PetData petData) {
        return "§7Increases most stats by §a" + Utils.roundNumber(petData.getLevel() * 0.1D, 1) + "%";
    }

    @Override
    public StatsBooster getStatsBooster(PetData petData) {
        return StatsBooster.create().putPercent(GameStats.values(), (double) petData.getLevel() * 0.1D);
    }

}
