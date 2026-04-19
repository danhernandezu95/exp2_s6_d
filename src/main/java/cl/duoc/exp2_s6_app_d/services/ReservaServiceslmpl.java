package cl.duoc.exp2_s6_app_d.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import cl.duoc.exp2_s6_app_d.model.Reserva;
import cl.duoc.exp2_s6_app_d.repository.ReservaRepository;

@Service
public class ReservaServiceslmpl implements ReservaServices {
    @Autowired
    ReservaRepository reservaRepository;

    @Override
    public List<Reserva> GetAllReserva() {
        return reservaRepository.findAll();
    }

    @Override
    public Optional<Reserva> GetReservaByID(Long id) {
        return reservaRepository.findById(id);
    }

    @Override
    public Reserva CreateReserva(Reserva nuevo) {
        return reservaRepository.saveAndFlush(nuevo);
    }

    @Override
    public Reserva ModifyReserva(Reserva nuevo) {
        return reservaRepository.saveAndFlush(nuevo);
    }

    @Override
    public Reserva DeleteReserva(Long id) {
        Reserva ret = reservaRepository.findById(id).get();
        ret.setVigencia(false);
        return ret;
    }

    @Override
    public List<Reserva> GetAllReservaByPacienteID(Long id) {
        Reserva ex = new Reserva();
        ex.setPacienteID(id);
        return reservaRepository.findAll(Example.of(ex));
    }

    @Override
    public Boolean Booked(String fechaHora, Long medicoID) {
        Boolean ret = false;
        Reserva ex = new Reserva();
        ex.setMedicoID(medicoID);
        ex.setVigencia(true);
        List<Reserva> reservas = reservaRepository.findAll(Example.of(ex));
        for (Reserva item : reservas) {
            if (item.getFechaHora().compareToIgnoreCase(fechaHora) == 0) ret = true;
        }
        return ret;
    }

    @Override
    public Reserva CancelReserva(Long pacienteID, Long medicoID, String fechaHora) {
        Reserva ex = new Reserva();
        ex.setPacienteID(pacienteID);
        ex.setMedicoID(medicoID);
        ex.setFechaHora(fechaHora);
        Reserva ret = reservaRepository.findAll(Example.of(ex)).getFirst();
        ret.setVigencia(false);
        return ret;
    }
}
