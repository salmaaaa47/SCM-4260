package com.salma.service_a.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver;
import org.springframework.ws.soap.server.endpoint.SoapFaultDefinition;
import org.springframework.ws.soap.server.endpoint.SoapFaultDefinition;
import java.util.Properties;


@EnableWs
@Configuration
public class WebServiceConfig {


    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet>
    messageDispatcherServlet(ApplicationContext applicationContext) {

        MessageDispatcherServlet servlet =
                new MessageDispatcherServlet();

        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);

        return new ServletRegistrationBean<>(
                servlet,
                "/ws/*"
        );
    }



    @Bean(name = "availability")
    public DefaultWsdl11Definition availabilityWsdl(
            XsdSchema availabilitySchema) {

        DefaultWsdl11Definition wsdl =
                new DefaultWsdl11Definition();

        wsdl.setPortTypeName("AvailabilityPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace(
                "http://salma.com/availability"
        );
        wsdl.setSchema(availabilitySchema);

        return wsdl;
    }



    @Bean
    public XsdSchema availabilitySchema() {

        return new SimpleXsdSchema(
                new ClassPathResource(
                        "schema/availability.xsd"
                )
        );
    }
   @Bean
public org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver soapFaultResolver() {

    org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver resolver =
            new org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver();

    java.util.Properties mappings = new java.util.Properties();

    mappings.setProperty(
            SoapFaultException.class.getName(),
            "CLIENT"
    );

    resolver.setExceptionMappings(mappings);

    return resolver;
}
}