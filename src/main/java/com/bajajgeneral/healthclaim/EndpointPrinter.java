package com.bajajgeneral.healthclaim;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@Component
public class EndpointPrinter implements CommandLineRunner {

    private final RequestMappingHandlerMapping mapping;

    // <- request the main requestMappingHandlerMapping bean explicitly
    public EndpointPrinter(@Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping mapping) {
        this.mapping = mapping;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== REGISTERED ENDPOINTS ===");
        mapping.getHandlerMethods().forEach((info, method) -> {
            System.out.println(info + " -> " + method.getMethod().getDeclaringClass().getSimpleName()
                    + "." + method.getMethod().getName());
        });
        System.out.println("=== END ===");
    }
}
