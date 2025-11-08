package com.example.demo.config;

import com.example.demo.ws.CompteSoapService;
import org.apache.cxf.Bus;
import org.apache.cxf.bus.spring.SpringBus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class CxfConfig {

    private final CompteSoapService compteSoapService;

    // Injection via constructeur
    public CxfConfig(CompteSoapService compteSoapService) {
        this.compteSoapService = compteSoapService;
    }

    // Bean CXF Bus
    @Bean
    @Primary
    public Bus cxfBus() {
        return new SpringBus();
    }

    // Endpoint JAX-WS
    @Bean
    public EndpointImpl endpoint(Bus bus) {
        EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);
        endpoint.publish("/ws");
        return endpoint;
    }
}
