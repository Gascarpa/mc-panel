package com.scarparo.mc_panel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.scarparo.mc_panel.port.PluginCatalogPort;
import com.scarparo.mc_panel.model.PluginInfo;

@Service
public class PluginService {

    private final PluginCatalogPort catalog;

    public PluginService(PluginCatalogPort catalog){
        this.catalog = catalog;
    }

    public List<PluginInfo> listarPlugins(){
        return catalog.findAll();
    }

    public boolean alternarEstado(String fileName, boolean enabled){
        return catalog.updateEnabled(fileName, enabled);
    }

}
