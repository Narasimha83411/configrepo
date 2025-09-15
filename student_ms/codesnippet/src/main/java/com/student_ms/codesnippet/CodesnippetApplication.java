package com.student_ms.codesnippet;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.logging.Logger;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
@RefreshScope
public class CodesnippetApplication {
//	@Value("${address.service.url}")
//	private String addressMS_url;



	public static void main(String[] args) {
		SpringApplication.run(CodesnippetApplication.class, args);


	}
//	@Bean
//	public WebClient webClient(){
//		WebClient webclinet = WebClient.builder().baseUrl(addressMS_url).build();
//
//		return webclinet;
//	}


}
