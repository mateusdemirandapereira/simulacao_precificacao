package com.shoppingreal.simulacao_precificacao.config;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LocalDatabaseInitializer {

	@Bean
	public CommandLineRunner inicializarBancoLocal(@Qualifier("localDataSource") DataSource dataSource) {

		return args -> {

			String sql = """
					CREATE TABLE IF NOT EXISTS precificacao (
						loja INT NOT NULL,
						codigo_produto INT NOT NULL,
						preco_fabrica DOUBLE NOT NULL,
						ipi DOUBLE,
						outras_nf DOUBLE,
						imposto_retido DOUBLE,
						credito_icms DOUBLE,
						credito_pis_cofins DOUBLE,
						frete_deduzido DOUBLE,
						custo_contabil DOUBLE,
						juros_prazo_frete DOUBLE,
						juros_prazo_mercadoria DOUBLE,
						perdas DOUBLE,
						operacao_logistica DOUBLE,
						descarreto DOUBLE,
						funef DOUBLE,
						incentivo DOUBLE,
						custo_corrigido DOUBLE,
						preco_custo DOUBLE,
						data_precificacao DATE,
						PRIMARY KEY (loja, codigo_produto)
					)
					""";

			String sqlFluxoCaixa = """
					CREATE TABLE IF NOT EXISTS fluxo_caixa (
						id INT AUTO_INCREMENT PRIMARY KEY,
						data DATE NOT NULL,
						loja VARCHAR(100) NOT NULL,
						movimentacao VARCHAR(255) NOT NULL,
						tipo VARCHAR(50) NOT NULL,
						valor DOUBLE NOT NULL
					)
					""";
			
			

			try (Connection conexao = dataSource.getConnection();
				 Statement statement = conexao.createStatement()) {

				statement.execute(sqlFluxoCaixa);				
				

				// <-- ALTERADO AQUI:
				if (!colunaExiste(conexao, "fluxo_caixa", "caixa")) {
					statement.execute("ALTER TABLE fluxo_caixa ADD COLUMN caixa VARCHAR(50) NOT NULL DEFAULT 'CAIXA_01' AFTER loja");
				}

				if (!colunaExiste(conexao, "fluxo_caixa", "observacao")) {
					statement.execute("ALTER TABLE fluxo_caixa ADD COLUMN observacao VARCHAR(255) AFTER valor");
				}

				System.out.println("Tabela fluxo_caixa inicializada com sucesso!");

				statement.execute(sql);
				System.out.println("Tabela precificacao inicializada com sucesso!");

			} catch (SQLException e) {
				throw new RuntimeException("Erro ao inicializar as tabelas no MySQL local.", e);
			}
		};
	}
	
	// <-- ADICIONADO NO FINAL DA CLASSE:
	private boolean colunaExiste(Connection conexao, String tabela, String coluna) throws SQLException {
		DatabaseMetaData metaData = conexao.getMetaData();
		try (ResultSet rs = metaData.getColumns(conexao.getCatalog(), null, tabela, coluna)) {
			return rs.next();
		}
	}

}
