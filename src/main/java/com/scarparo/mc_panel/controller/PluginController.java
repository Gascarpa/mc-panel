package com.scarparo.mc_panel.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.scarparo.mc_panel.model.PluginInfo;
import com.scarparo.mc_panel.service.PluginService;

@RestController
@RequestMapping("/api/plugins")
public class PluginController {

    private final PluginService pluginService;

    public PluginController(PluginService pluginService) {
        this.pluginService = pluginService;
    }

    @GetMapping
    public List<PluginInfo> listar() {
        return pluginService.listarPlugins();
    }

    @PatchMapping("/enabled")
    public ResponseEntity<Void> atualizarEstado(@RequestBody TogglePluginRequest request) {
        boolean atualizado = pluginService.alternarEstado(request.fileName(), request.enabled());
        if (!atualizado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    public record TogglePluginRequest(String fileName, boolean enabled) {}
}