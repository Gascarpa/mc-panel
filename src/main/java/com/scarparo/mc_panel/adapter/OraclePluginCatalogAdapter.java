package com.scarparo.mc_panel.adapter;

import java.util.List;

import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.scarparo.mc_panel.model.PluginInfo;
import com.scarparo.mc_panel.port.PluginCatalogPort;

@Repository
@Profile("oracle")
public class OraclePluginCatalogAdapter implements PluginCatalogPort {
    
    private final JdbcTemplate jdbcTemplate;

    public OraclePluginCatalogAdapter(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<PluginInfo> findAll(){
        String sql = """ 
            SELECT id, nome, arquivo_jar, Ligado_Desligado, TamanhoBytes, data_criacao
            From PluginInfo
            ORDER BY nome ASC
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new PluginInfo(rs.getString("nome"), 
        rs.getString("arquivo_jar"), 
        rs.getInt("Ligado_Desligado")==1,
        rs.getLong("TamanhoBytes")
        ) );
    }

    @Override
    public boolean updateEnabled(String filename, boolean enabled){
        String sql = """ 
            UPDATE PluginInfo
            SET Ligado_Desligado = ?
            Where arquivo_jar = ?
        """;

        int status = enabled ? 1 : 0;
        int linhasAfetadas = jdbcTemplate.update(sql, status, filename);

        if (linhasAfetadas > 0){
            
            return true;
        }
        return false;

    }



}
