package cl.duoc.exp2_s6_app_d.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.exp2_s6_app_d.model.Medico;
import cl.duoc.exp2_s6_app_d.repository.MedicoRepository;

@Service
public class MedicoServiceslmpl implements MedicoServices {
    @Autowired
    MedicoRepository medicoRepository;

    @Override
    public List<Medico> GetAllMedico() {
        return medicoRepository.findAll();
    }

    @Override
    public Optional<Medico> GetMedicoByID(Long id) {
        return medicoRepository.findById(id);
    }
}
