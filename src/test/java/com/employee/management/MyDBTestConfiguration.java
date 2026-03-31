package com.employee.management;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.utility.DockerImageName;

import java.util.Random;

@TestConfiguration(proxyBeanMethods = false)
public class MyDBTestConfiguration {

	@Bean
	@ServiceConnection
	MySQLContainer<?> mysqlContainer() {
		MySQLContainer<?> mysql =  new MySQLContainer<>(DockerImageName.parse("mysql:8.1.0"))
				.withDatabaseName("employee_management_test" + new Random().nextInt(100000));

		mysql.start();
		return mysql;
	}

}
