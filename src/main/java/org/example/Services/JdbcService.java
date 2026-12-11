package org.example.Services;

import org.example.config.ConexionBD;
import org.example.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class JdbcService {
    public int importarClientes(
            List<Cliente> clientes) {

        int insertados = 0;

        try(Connection con =
                    ConexionBD.getConnection()) {

            for (Cliente cliente : clientes) {

                String comprobar =
                        """
                        SELECT id
                        FROM cliente
                        WHERE nombre = ?
                        """;

                PreparedStatement psExiste =
                        con.prepareStatement(comprobar);

                psExiste.setString(
                        1,
                        cliente.getNombre());

                ResultSet rs =
                        psExiste.executeQuery();

                if(!rs.next()) {

                    String insertar =
                            """
                            INSERT INTO cliente
                            (
                            nombre,
                            tipo,
                            fecha_alta,
                            persona_contacto,
                            telefono_contacto,
                            ultima_cita
                            )
                            VALUES
                            (?,?,?,?,?,?)
                            """;

                    PreparedStatement psInsert =
                            con.prepareStatement(insertar);

                    psInsert.setString(
                            1,
                            cliente.getNombre());

                    psInsert.setString(
                            2,
                            cliente.getTipo().name());

                    psInsert.setDate(
                            3,
                            java.sql.Date.valueOf(
                                    cliente.getFechaAlta()));

                    psInsert.setString(
                            4,
                            cliente.getPersonaContacto());

                    psInsert.setString(
                            5,
                            cliente.getTelefonoContacto());

                    psInsert.setDate(
                            6,
                            cliente.getUltimaCita() == null
                                    ? null
                                    : java.sql.Date.valueOf(
                                    cliente.getUltimaCita()));

                    psInsert.executeUpdate();

                    insertados++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return insertados;
    }

    public void facturacionPorCliente() {

        String sql =
                """
                SELECT
                c.id,
                c.nombre,
                SUM(ci.importe) AS total
                FROM cliente c
                JOIN cita ci
                ON c.id = ci.cliente_id
                GROUP BY c.id,c.nombre
                """;

        try(Connection con =
                    ConexionBD.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql);
            ResultSet rs =
                    ps.executeQuery()) {

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " "
                                + rs.getString("nombre")
                                + " "
                                + rs.getDouble("total")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
