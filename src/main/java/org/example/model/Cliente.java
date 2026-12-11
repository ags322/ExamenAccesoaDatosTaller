package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    private Integer id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private TipoCliente tipo;

    @Column(name = "persona_contacto")
    private String personaContacto;

    @Column(name = "ultima_cita")
    private LocalDate ultimaCita;

    @OneToMany(
            mappedBy = "cliente",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Cita> citas = new ArrayList<>();
}