package co.com.sofka.ms_cuentas.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "cliente_snapshot")
@Data
public class ClienteSnapshot {

    @Id
    private Long id;

    private String nombre;

    private String identificacion;

    private String direccion;

    private String telefono;

    private LocalDateTime fechaCreacion;

}
