package cl.duoc.exp2_s6_app_d.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "RESERVAS")
public class Reserva {
    
    @Id
    @Column(name = "RESERVA_ID")
    Long reservaID;

    @Column(name = "MEDICO_ID")
    Long medicoID;

    @Column(name = "PACIENTE_ID")
    Long pacienteID;

    @Column(name = "FECHA_HORA")
    String fechaHora;

    @Column(name = "VIGENCIA")
    Boolean vigencia;

}
