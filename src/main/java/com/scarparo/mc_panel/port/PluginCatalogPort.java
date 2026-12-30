package com.scarparo.mc_panel.port;

import java.util.List;

import com.scarparo.mc_panel.model.PluginInfo;

public interface PluginCatalogPort {
    
    List<PluginInfo> findAll();

    boolean updateEnabled(String fileName, boolean enabled);

}
