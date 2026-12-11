package org.example.Services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.model.Cliente;

import java.io.File;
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
}