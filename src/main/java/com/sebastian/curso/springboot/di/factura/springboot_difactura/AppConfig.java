package com.sebastian.curso.springboot.di.factura.springboot_difactura;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.sebastian.curso.springboot.di.factura.springboot_difactura.models.Item;
import com.sebastian.curso.springboot.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource(value = "classpath:data.properties", encoding = "UTF-8")
public class AppConfig {

    @Bean
    List<Item> itemsInvoice() {
        Product p1 = new Product("Camara Canon", 100);
        Product p2 = new Product("Camara Sony", 440);
        return Arrays.asList(
                new Item(p1, 2),
                new Item(p2, 4)
        );
    }

    @Bean
    @Primary
    List<Item> itemsInvoiceOffice() {
        Product p1 = new Product("Monitor Asus 24", 700);
        Product p2 = new Product("Notebook Razer", 600);
        Product p3 = new Product("Teclado Logiteg", 100);
        Product p4 = new Product("Impresora Canon", 60);
        return Arrays.asList(
                new Item(p1, 3),
                new Item(p2, 3),
                new Item(p3, 6),
                new Item(p4, 2)
        );
    }
}
