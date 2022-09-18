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

package net.novaplay.skyblock.item.custom.dragon.superior;

import cn.nukkit.item.Item;
import net.novaplay.skyblock.game.GameRarity;
import net.novaplay.skyblock.game.booster.StatsBooster;
import net.novaplay.skyblock.game.stats.GameStats;
import net.novaplay.skyblock.item.ItemType;
import net.novaplay.skyblock.item.ability.IAbility;
import net.novaplay.skyblock.item.custom.dragon.DragonArmor;
import net.novaplay.skyblock.item.registry.AbstractGameItem;
import net.novaplay.skyblock.item.registry.set.PieceItem;
import net.novaplay.skyblock.registry.GameItemRegistry;
import net.novaplay.skyblock.registry.ItemAbilityRegistry;
import net.novaplay.skyblock.util.Color;

public class SuperiorDragonChestplate extends AbstractGameItem implements DragonArmor {

    @Override
    public String getDisplayName() {
        return "Superior Dragon Chestplate";
    }

    @Override
    public GameRarity getRarity() {
        return GameRarity.LEGENDARY;
    }

    @Override
    public ItemType getItemType() {
        return ItemType.CHESTPLATE;
    }

    @Override
    public int getId() {
        return Item.LEATHER_TUNIC;
    }

    @Override
    public int getDamage() {
        return 0;
    }

    @Override
    public boolean isModifiable() {
        return true;
    }

    @Override
    public Color getColor() {
        return new Color(242, 223, 17);
    }

    @Override
    public IAbility getAbility() {
        return ItemAbilityRegistry.SUPERIOR_BLOOD;
    }

    @Override
    public Type getType() {
        return Type.SUPERIOR;
    }

    @Override
    public PieceItem getHelmet() {
        return (PieceItem) GameItemRegistry.SUPERIOR_DRAGON_HELMET;
    }

    @Override
    public PieceItem getChestplate() {
        return (PieceItem) GameItemRegistry.SUPERIOR_DRAGON_CHESTPLATE;
    }

    @Override
    public PieceItem getLeggings() {
        return (PieceItem) GameItemRegistry.SUPERIOR_DRAGON_LEGGINGS;
    }

    @Override
    public PieceItem getBoots() {
        return (PieceItem) GameItemRegistry.SUPERIOR_DRAGON_BOOTS;
    }

    @Override
    public int getStackSize() {
        return 1;
    }

    @Override
    public StatsBooster getStatsBooster() {
        return StatsBooster.create().
                put(GameStats.STRENGTH, 10).
                put(GameStats.CRITICAL_CHANCE, 2).
                put(GameStats.CRITICAL_DAMAGE, 10).
                put(GameStats.HEALTH, 150).
                put(GameStats.DEFENSE, 190).
                put(GameStats.SPEED, 3).
                put(GameStats.INTELLIGENCE, 25);
    }

}
