package com.shoppingreal.simulacao_precificacao.config;

import org.sqlite.SQLiteDataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class SQLiteConfig {
	
	@Bean(name = "sqliteDataSource", defaultCandidate = false)
	@ConfigurationProperties(prefix = "app.datasource.sqlite")
	public SQLiteDataSource sqliteDataSource() {
		
		return new SQLiteDataSource();
	}
	

}
