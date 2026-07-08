package io.canvasmc.horizon.horizonexamples;

import org.bukkit.plugin.java.JavaPlugin;

public class ExampleHorizonPaperPlugin extends JavaPlugin {

    @Override
    public void onLoad() {
        getLogger().info("Test1: " + JavaPlugin.getPlugin(ExampleHorizonPaperPlugin.class).getName());
        getLogger().info("Test2: " + JavaPlugin.getProvidingPlugin(TransformerExample.class).getName());
    }

    @Override
    public void onEnable() {
        getLogger().info("Hello!");
    }
}
