package com.isuru.lottery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.isuru")
@EntityScan(basePackages = "com.isuru.lottery.entity")
@EnableJpaRepositories(basePackages = "com.isuru.lottery.repository")
public class LotteryMain {
	public static void main(String[] args) {
		SpringApplication.run(LotteryMain.class, args);
	}
}
