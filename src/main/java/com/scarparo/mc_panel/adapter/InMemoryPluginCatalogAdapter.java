package com.scarparo.mc_panel.adapter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.scarparo.mc_panel.model.PluginInfo;
import com.scarparo.mc_panel.port.PluginCatalogPort;

@Repository
public class InMemoryPluginCatalogAdapter implements PluginCatalogPort {
    
    private final Map<String, PluginInfo> plugins = new HashMap<>();
    
    public InMemoryPluginCatalogAdapter(){

        PluginInfo essentials = new PluginInfo("EssentialsX", "EssentialsX-2.22.1.jar", true, 4_600_000L);
        plugins.put(essentials.fileName(), essentials);
    }

    @Override
    public List<PluginInfo> findAll() {
        
        return new ArrayList<>(plugins.values());
    }

    @Override
    public boolean updateEnabled(String fileName, boolean enabled) {
        PluginInfo atual = plugins.get(fileName);
        if(atual == null){
            return false;
        }

        PluginInfo teste = new PluginInfo(atual.name(), atual.fileName(), enabled, atual.sizeBytes());
        plugins.put(fileName, teste);

        return true;
    }

}
