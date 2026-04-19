package cl.duoc.exp2_s6_app_d.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.exp2_s6_app_d.model.Paciente;
import cl.duoc.exp2_s6_app_d.repository.PacienteRepository;

@Service
public class PacienteServiceslmpl implements PacienteServices {
    @Autowired
    PacienteRepository pacienteRepository;

    @Override
    public List<Paciente> GetAllPaciente() {
        return pacienteRepository.findAll();
    }

    @Override
    public Optional<Paciente> GetPacienteByID(Long id) {
        return pacienteRepository.findById(id);
    }
}
