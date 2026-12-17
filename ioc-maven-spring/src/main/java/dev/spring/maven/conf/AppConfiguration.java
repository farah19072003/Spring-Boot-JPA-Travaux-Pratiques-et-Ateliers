package dev.spring.maven.conf;
import org.springframework.context.annotation.ComponentScan; 
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"dev.spring.maven.dao", "dev.spring.maven.metier"})
public class AppConfiguration {

}
