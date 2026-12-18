package org.example.config;

import org.example.DbInit;
import org.example.DbInitCondition;
import org.springframework.context.annotation.*;

import javax.xml.stream.Location;

@Configuration
@Import({MyConfig.class, MyConfig2.class})
@ImportResource(locations = "classpath:ios-settings.xml")
@PropertySource("classpath:application.properties")
public class MainMyConfig {

    @Bean(name = "dbInit", initMethod = "init", destroyMethod = "destroy")
    @Conditional(DbInitCondition.class)
    public DbInit dbInit() {
        return new DbInit();
    }
}
