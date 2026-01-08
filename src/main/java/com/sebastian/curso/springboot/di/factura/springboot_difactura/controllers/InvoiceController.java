package com.sebastian.curso.springboot.di.factura.springboot_difactura.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sebastian.curso.springboot.di.factura.springboot_difactura.models.Client;
import com.sebastian.curso.springboot.di.factura.springboot_difactura.models.Invoice;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    @Autowired
    private Invoice invoice;

    @GetMapping("/show")
    public Invoice show() {
        /*
            Creamos un nuevo objeto Invoice para no exponer el bean gestionado por Spring
            Al realizar esto, no se genera un problema de referencia circular al serializar el objeto a JSON, por lo que no es necesario usar @JsonIgnoreProperties en las clases Client e Invoice
            Si uno no hace esto, se utilizara la misma instancia del bean en todas las llamadas al endpoint /invoices/show, lo que puede llevar a resultados inesperados si el bean es modificado en alguna parte del codigo
         */

        String name = invoice.getClient().getName();
        String lastname = invoice.getClient().getLastename();

        Client client = new Client(name, lastname);
        Invoice newInvoice = new Invoice();
        newInvoice.setClient(client);
        newInvoice.setDescription(invoice.getDescription());
        newInvoice.setItems(invoice.getItems());

        return newInvoice;
    }

}
