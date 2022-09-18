package net.novaplay.skyblock;

import cn.nukkit.entity.Entity;
import cn.nukkit.level.generator.Generator;
import cn.nukkit.plugin.PluginBase;
import cn.nukkit.utils.Config;
import cn.nukkit.utils.ConfigSection;
import com.google.gson.Gson;
import lombok.Getter;
import net.novaplay.skyblock.command.*;
import net.novaplay.skyblock.entity.crystal.EntityCrystal;
import net.novaplay.skyblock.entity.minion.EntityMinion;
import net.novaplay.skyblock.entity.orb.EntityOrb;
import net.novaplay.skyblock.game.GameHolder;
import net.novaplay.skyblock.game.date.GameCalender;
import net.novaplay.skyblock.game.server.GameServer;
import net.novaplay.skyblock.game.server.ServerSize;
import net.novaplay.skyblock.game.server.ServerType;
import net.novaplay.skyblock.level.LevelUtil;
import net.novaplay.skyblock.level.VoidGenerator;
import net.novaplay.skyblock.level.block.BlockAnvilOverride;
import net.novaplay.skyblock.level.block.BlockEnchantingTableOverride;
import net.novaplay.skyblock.level.block.BlockFarmlandOverride;
import net.novaplay.skyblock.level.block.BlockOverride;
import net.novaplay.skyblock.listener.DamageListener;
import net.novaplay.skyblock.listener.ItemHandlerListener;
import net.novaplay.skyblock.listener.PlayerListener;
import net.novaplay.skyblock.listener.SkullListener;
import net.novaplay.skyblock.scheduler.TaskExecutor;
import net.novaplay.skyblock.util.CommandUtil;
import net.novaplay.skyblock.util.DefaultUtils;
import net.novaplay.skyblock.util.EventUtil;
import net.novaplay.skyblock.util.Timings;

import java.io.File;

public class SkyBlockPlugin extends PluginBase {

    public static final Gson GSON = new Gson();

    @Getter
    private static SkyBlockPlugin instance;
    @Getter
    private static Config serverConfig;

    @Override
    public void onLoad() {
        instance = this;

        try {
            Class.forName("net.novaplay.skyblock.registry.Registries");
        } catch(Throwable e) {
            e.printStackTrace();
            this.getPluginLoader().disablePlugin(this);
            return;
        }

        this.saveResource("entities/textures/crystal.skin.png");
        this.saveResource("entities/textures/minion.skin.png");
        this.saveResource("entities/crystal.geometry.json");
        this.saveResource("entities/minion.geometry.json");

        Generator.addGenerator(VoidGenerator.class, "void", Generator.TYPE_FLAT);

        Entity.registerEntity("Minion", EntityMinion.class, true);
        Entity.registerEntity("Crystal", EntityCrystal.class, true);
        Entity.registerEntity("PowerOrb", EntityOrb.class, true);

        this.getLogger().info("Load skyblock server...");
        final ConfigSection configSection = new ConfigSection();
        configSection.put("ServerType", ServerType.HUB.name());
        configSection.put("ServerSize", ServerSize.MEGA.name());
        serverConfig = new Config(new File(getDataFolder() + "/server.yml"), Config.YAML, configSection);

        final GameServer gameServer = GameHolder.getGameServer();
        this.getServer().setPropertyString("motd", "§r§6SkyBlock §r§7" + gameServer.getDisplayId());

        LevelUtil.init(this, gameServer.getType());
        this.getLogger().info("SkyBlock server information:");
        this.getLogger().info("UniqueId: " + gameServer.getUniqueId());
        this.getLogger().info("Display: " + gameServer.getDisplayId());
        this.getLogger().info("Type: " + gameServer.getType());
        this.getLogger().info("Loaded skyblock server successfully!");
    }

    @Override
    public void onEnable() {
        EventUtil.registerListener(new SkullListener());
        EventUtil.registerListener(new PlayerListener());
        EventUtil.registerListener(new DamageListener());
        EventUtil.registerListener(new ItemHandlerListener());

        CommandUtil.register(new CreativeMenuCommand());
        CommandUtil.register(new NewTimingsCommand());
        CommandUtil.register(new SbClearCommand());
        CommandUtil.register(new SetStatsCommand());
        CommandUtil.register(new GivePetCommand());
        CommandUtil.register(new GivePetXpCommand());
        CommandUtil.register(new GiveMinionCommand());
        CommandUtil.register(new GiveCommand());
        CommandUtil.register(new GiveItemToCommand());
        CommandUtil.register(new EnchantCommand());
        CommandUtil.register(new ViewRecipeCommand());
        CommandUtil.register(new EffectCommand());
        CommandUtil.register(new GivePotionCommand());
        TaskExecutor.repeating(() -> Timings.addEntityCount(this.getServer().getDefaultLevel().getEntities().length), 10);
        TaskExecutor.repeating(() -> this.getServer().getLevels().values().forEach(level -> level.setTime(GameCalender.getCurrentLevelTime(level))), 166);

        BlockOverride.register(new BlockFarmlandOverride());
        BlockOverride.register(new BlockEnchantingTableOverride());
        BlockOverride.register(new BlockAnvilOverride());
        DefaultUtils.init(this);
    }

    @Override
    public void onDisable() {

    }

}
