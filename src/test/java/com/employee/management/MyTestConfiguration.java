package com.employee.management;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.utility.DockerImageName;

import java.util.Random;

@TestConfiguration(proxyBeanMethods = false)
public class MyTestConfiguration  {

	@Bean
	@ServiceConnection
	MySQLContainer<?> mysqlContainer() {
		return new MySQLContainer<>(DockerImageName.parse("mysql:8.1.0"))
				.withDatabaseName("employee_management_test" + new Random().nextInt(100000));
	}
}
