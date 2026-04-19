package cl.duoc.exp2_s6_app_d.services;

import java.util.List;
import java.util.Optional;

import cl.duoc.exp2_s6_app_d.model.Medico;

public interface MedicoServices {
    List<Medico> GetAllMedico();
    Optional<Medico> GetMedicoByID(Long id);
}
