package cl.duoc.exp2_s6_app_d.services;

import java.util.List;
import java.util.Optional;

import cl.duoc.exp2_s6_app_d.model.Reserva;

public interface ReservaServices {
    List<Reserva> GetAllReserva();
    Optional<Reserva> GetReservaByID(Long id);
    Reserva CreateReserva(Reserva nuevo);
    Reserva ModifyReserva(Reserva nuevo);
    Reserva DeleteReserva(Long id);
    List<Reserva> GetAllReservaByPacienteID(Long id);
    Boolean Booked(String fechaHora, Long medicoID);
    Reserva CancelReserva(Long pacienteID, Long medicoID, String fechaHora);
}
