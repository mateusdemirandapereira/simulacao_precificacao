package com.shoppingreal.simulacao_precificacao.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SQLiteInitializer {
	
	@Bean
	public CommandLineRunner inicializarSQLite(@Qualifier("sqliteDataSource") DataSource dataSource) {
		
		return args -> {
			
			String sql = """
					
						create table if not exists precificacao (
							loja integer not null,
							codigo_produto integer not null,
							preco_fabrica real not null,
							ipi real,
							outras_nf real,
							imposto_retido real,
							credito_icms real,
							credito_pis_cofins real,
							frete_deduzido real,
							custo_contabil real,
							juros_prazo_frete real,
							juros_prazo_mercadoria real,
							perdas real,
							operacao_logistica real,
							descarreto real,
							funef real,
							incentivo real,
							
							custo_corrigido real,
							preco_custo real,
							data_precificacao date,
							primary key(loja, codigo_produto)) """;
			
			
			
			String sqlFluxoCaixa = """
				    create table if not exists fluxo_caixa (
				        id integer primary key autoincrement,
				        data date not null,
				        loja text not null,
				        movimentacao text not null,
				        tipo text not null,
				        valor real not null
				    ) """;
			
			try (Connection	 conexao = dataSource.getConnection()) {
				
				Statement statement = conexao.createStatement();
				
				
				statement.execute(sqlFluxoCaixa);
				System.out.println("Tabela fluxo_caixa inicializada com sucesso!");
				
				statement.execute(sql);
				
				System.out.println("Tabela precificacao inicializa com sucesso!");
			} catch (SQLException e) {
				
				throw new RuntimeException("Erro ao inicializar a tabela precificacao no SQLite.", e);
			}
		};
		
	}

}
