package cl.duoc.exp2_s6_app_d.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import cl.duoc.exp2_s6_app_d.model.Medico;
import cl.duoc.exp2_s6_app_d.model.Paciente;
import cl.duoc.exp2_s6_app_d.model.Reserva;
import cl.duoc.exp2_s6_app_d.services.MedicoServices;
import cl.duoc.exp2_s6_app_d.services.PacienteServices;
import cl.duoc.exp2_s6_app_d.services.ReservaServices;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/clinica")
public class ReservaController {
    @Autowired
    ReservaServices reservaService;

    @Autowired
    MedicoServices medicoService;

    @Autowired
    PacienteServices pacienteService;

    public ReservaController() { }

    @GetMapping("/reservas")
    public ResponseEntity<List<Reserva>> GetReservas() {
        return ResponseEntity.ok(reservaService.GetAllReserva());
    }

    @GetMapping("/reservas/{id}")
    public ResponseEntity<Reserva> GetReservaByID (@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.GetReservaByID(id).get());
    }

    @GetMapping("/medicos")
    public ResponseEntity<List<Medico>> GetMedicos() {
        return ResponseEntity.ok(medicoService.GetAllMedico());
    }

    @GetMapping("/medicos/{id}")
    public ResponseEntity<Medico> GetMedicoByID(@PathVariable Long id) {
        return ResponseEntity.ok(medicoService.GetMedicoByID(id).get());
    }

    @GetMapping("/pacientes")
    public ResponseEntity<List<Paciente>> GetPacientes() {
        return ResponseEntity.ok(pacienteService.GetAllPaciente());
    }

    @GetMapping("/pacientes/{id}")
    public ResponseEntity<Paciente> GetPacienteByID(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.GetPacienteByID(id).get());
    }

    @GetMapping("/reservaspacientes/{id}")
    public ResponseEntity<List<Reserva>> GetReservasByPacienteID(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.GetAllReservaByPacienteID(id));
    }

    @GetMapping("/disponibilidad/{fechaHora}/{medicoID}")
    public ResponseEntity<Boolean> GetBookedBy(@PathVariable String fechaHora, @PathVariable Long medicoID) {
        return ResponseEntity.ok(reservaService.Booked(fechaHora, medicoID));
    }

    @PostMapping("/crearreserva")
    public ResponseEntity<Boolean> CrearReserva(@Valid @RequestBody Reserva reserva) {
        if (reservaService.Booked(reserva.getFechaHora(), reserva.getMedicoID())) {
            return ResponseEntity.ok(false);
        }
        else {
            reserva.setFechaHora(reserva.getFechaHora());
            reservaService.CreateReserva(reserva);
            return ResponseEntity.ok(true);
        }
    }

    @DeleteMapping("/cancelarreserva/{pacienteID}/{medicoID}/{fechaHora}")
    public ResponseEntity<Reserva> CancelarReserva(@PathVariable Long pacienteID, @PathVariable Long medicoID,
        @PathVariable String fechaHora) {
        return ResponseEntity.ok(reservaService.CancelReserva(pacienteID, medicoID, fechaHora));
    }

    @PutMapping("/modificarreserva")
    public ResponseEntity<Reserva> ModifyReserva(@Valid @RequestBody Reserva reserva) {
        return ResponseEntity.ok(reservaService.ModifyReserva(reserva));
    }
}
