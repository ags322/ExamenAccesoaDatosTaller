package org.example.Services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.model.Cliente;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public class FicherosService {

    public List<Cliente> leerClientes() {

        try {

            ObjectMapper mapper =
                    new ObjectMapper();

            mapper.registerModule(
                    new JavaTimeModule()
            );

            return mapper.readValue(
                    new File("clientes.json"),
                    new TypeReference<List<Cliente>>() {}
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void generarAgenda(
            LocalDate fecha,
            List<Cliente> clientes) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter("agenda.txt"))) {

            clientes.stream()

                    .flatMap(c ->
                            c.getCitas().stream())

                    .filter(c ->
                            c.getFecha().equals(fecha))

                    .sorted(
                            Comparator.comparing(
                                    c ->
                                            c.getCliente()
                                                    .getNombre()))

                    .forEach(cita -> {

                        try {

                            bw.write(
                                    cita.getCliente()
                                            .getNombre());

                            bw.newLine();

                            bw.write(
                                    cita.getMotivo());

                            bw.newLine();
                            bw.newLine();

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}