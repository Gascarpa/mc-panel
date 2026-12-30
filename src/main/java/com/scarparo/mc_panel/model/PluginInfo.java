package com.scarparo.mc_panel.model;

public record PluginInfo (
    String name, 
    String fileName, 
    boolean enabled, 
    long sizeBytes
)
{
}
