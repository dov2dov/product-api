package org.example.productapi.config.db

import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@Configuration
@EnableJpaRepositories(basePackages = ["org.example.productapi.repository"])
class CommerceDataSourceConfig