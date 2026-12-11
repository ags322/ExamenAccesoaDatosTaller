package org.example.main;

import org.example.Services.FicherosService;
import org.example.Services.HibernateService;
import org.example.Services.JdbcService;
import org.example.model.Cliente;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        FicherosService ficherosService = new FicherosService();
        JdbcService jdbcService = new JdbcService();
        HibernateService hibernateService = new HibernateService();

        List<Cliente> clientes =
                ficherosService.leerClientes();

        System.out.println(
                "Clientes leídos: " + clientes.size());

        int insertados =
                jdbcService.importarClientes(clientes);

        System.out.println(
                "Clientes importados: " + insertados);


        jdbcService.facturacionPorCliente();


        hibernateService.buscarFichaCompleta(1);

        hibernateService.citasCaras(500.0);
    }
}