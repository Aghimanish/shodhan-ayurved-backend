package com.ayurveda.shodhanayurveda;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@SpringBootApplication
public class ShodhanayurvedaApplication {

	public static void main(String[] args) {
		// Load environment variables from .env file
		loadEnvironmentVariables();
		
		SpringApplication.run(ShodhanayurvedaApplication.class, args);
	}
	
	private static void loadEnvironmentVariables() {
		try {
			Dotenv dotenv = Dotenv.configure()
					.directory("./")  // Look for .env in project root
					.ignoreIfMalformed()
					.ignoreIfMissing()
					.load();
			
			// Set system properties from .env file so Spring can access them
			dotenv.entries().forEach(entry -> {
				System.out.println("Dot env: "+entry.getKey()+" "+entry.getValue());
				System.setProperty(entry.getKey(), entry.getValue());
			});
			
			System.out.println("✅ Environment variables loaded from .env file");
			
		} catch (Exception e) {
			System.out.println("⚠️ Could not load .env file: " + e.getMessage());
		}
	}

	@Bean
	public CorsFilter corsFilter() {
		final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		final CorsConfiguration config = new CorsConfiguration();
		config.setAllowedOrigins(List.of("https://www.shodhanayurved.in", "https://shodhanayurved.in"));
		config.addAllowedHeader("*");
		config.addAllowedMethod("*");
		config.setAllowCredentials(true);
		source.registerCorsConfiguration("/**", config);
		return new CorsFilter(source);
	}

}
