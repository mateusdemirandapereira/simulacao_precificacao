package com.shoppingreal.simulacao_precificacao.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class LocalDataSourceConfig {

	@Bean(name = "localDataSource", defaultCandidate = false)
	@ConfigurationProperties(prefix = "app.datasource.local")
	public DataSource localDataSource() {
		return DataSourceBuilder.create().build();
	}

}
