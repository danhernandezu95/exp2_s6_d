package cl.duoc.exp2_s6_app_d.services;

import java.util.List;
import java.util.Optional;

import cl.duoc.exp2_s6_app_d.model.Paciente;

public interface PacienteServices {
    List<Paciente> GetAllPaciente();
    Optional<Paciente> GetPacienteByID(Long id);
}
