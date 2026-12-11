package org.example.Services;

import org.example.config.SessionFactoryProvider;
import org.example.model.Cita;
import org.example.model.Cliente;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HibernateService {
    public void guardarClienteConCita(
            Cliente cliente,
            Cita cita) {

        try(Session session =
                    SessionFactoryProvider
                            .getFactory()
                            .openSession()) {

            Transaction tx =
                    session.beginTransaction();

            cliente.getCitas().add(cita);
            cita.setCliente(cliente);

            session.persist(cliente);

            tx.commit();
        }
    }

    public Cliente buscarFichaCompleta(
            Integer idCliente) {

        try(Session session =
                    SessionFactoryProvider
                            .getFactory()
                            .openSession()) {

            return session.find(
                    Cliente.class,
                    idCliente);
        }
    }

    public void moverCita(
            Integer idCita,
            Integer idClienteNuevo) {

        try(Session session =
                    SessionFactoryProvider
                            .getFactory()
                            .openSession()) {

            Transaction tx =
                    session.beginTransaction();

            Cita cita =
                    session.find(
                            Cita.class,
                            idCita);

            Cliente cliente =
                    session.find(
                            Cliente.class,
                            idClienteNuevo);

            cita.setCliente(cliente);

            tx.commit();
        }
    }

    public List<Cita> citasCaras(
            Double importeMinimo) {

        try(Session session =
                    SessionFactoryProvider
                            .getFactory()
                            .openSession()) {

            return session
                    .createQuery(
                            """
                            FROM Cita c
                            WHERE c.importe > :importe
                            ORDER BY c.importe DESC
                            """,
                            Cita.class)
                    .setParameter(
                            "importe",
                            importeMinimo)
                    .list();
        }
    }
}
