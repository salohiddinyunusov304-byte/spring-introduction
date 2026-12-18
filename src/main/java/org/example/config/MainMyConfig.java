package org.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.ImportResource;

import javax.xml.stream.Location;

@Configuration
@Import({MyConfig.class, MyConfig2.class})
@ImportResource(locations = "classpath:ios-settings.xml")
public class MainMyConfig {
}
