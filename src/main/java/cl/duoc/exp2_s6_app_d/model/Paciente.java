package cl.duoc.exp2_s6_app_d.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "PACIENTES")
public class Paciente {

    @Id
    @Column(name = "PACIENTE_ID")
    Long pacienteID;

    @Column(name = "RUN")
    Long run;

    @Column(name = "DV")
    char dv;

    @Column(name = "PNOMBRE")
    String pNombre;

    @Column(name = "SNOMBRE")
    String sNombre;

    @Column(name = "PATERNO")
    String paterno;

    @Column(name = "MATERNO")
    String materno;
    
}
