package cl.duoc.exp2_s6_app_d.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.exp2_s6_app_d.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    
}
