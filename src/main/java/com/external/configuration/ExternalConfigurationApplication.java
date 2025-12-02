package com.external.configuration;

import com.external.configuration.beans.Machine;
import com.external.configuration.beans.Motor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class ExternalConfigurationApplication {

    @Autowired
    private Environment env;
    @Bean
    public Machine machine()
    {
        Machine machine = new Machine();
        machine.setHorsePower(env.getProperty("horsePower"));
        machine.setFuelType(env.getProperty("fuelType"));
        return machine;
    }
    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(ExternalConfigurationApplication.class,args);
        Motor motor = context.getBean("motor", Motor.class);
        Machine machine = context.getBean("machine",Machine.class);

        System.out.println("Motor---"+ motor);
        System.out.println("Machine---"+machine);
    }
}
