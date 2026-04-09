package OBenitez.SistemaTickets.Service;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.JPA.Ticket;
import OBenitez.SistemaTickets.Repository.TicketRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class TicketService {
    
    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }
    
    public Result GetAll() {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(ticketRepository.findAll());
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error interno del servidor: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetById(Long idTicket) {
        Result result = new Result();

        try {
            Optional<Ticket> optionalTicket = ticketRepository.findById(idTicket);

            if (optionalTicket.isPresent()) {
                result.Object = optionalTicket.get();
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Ticket no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error interno del servidor: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result Add(Ticket ticket) {
        Result result = new Result();

        try {
            if (ticket.getFechaCreacion() == null) {
                ticket.setFechaCreacion(LocalDateTime.now());
            }

            if (ticket.getEstado() == null || ticket.getEstado().trim().isEmpty()) {
                ticket.setEstado("ABIERTO");
            }

            Ticket ticketGuardado = ticketRepository.save(ticket);

            result.Object = ticketGuardado;
            result.Correct = true;
            result.StatusCode = 201;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al guardar ticket: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result Update(Long idTicket, Ticket ticket) {
        Result result = new Result();

        try {
            Optional<Ticket> optionalTicket = ticketRepository.findById(idTicket);

            if (optionalTicket.isPresent()) {
                Ticket ticketBD = optionalTicket.get();

                ticketBD.setTitulo(ticket.getTitulo());
                ticketBD.setDescripcion(ticket.getDescripcion());
                ticketBD.setPrioridad(ticket.getPrioridad());

                if (ticket.getEstado() != null && !ticket.getEstado().trim().isEmpty()) {
                    ticketBD.setEstado(ticket.getEstado());
                }

                ticketBD.setCreador(ticket.getCreador());
                ticketBD.setAgente(ticket.getAgente());

                Ticket ticketActualizado = ticketRepository.save(ticketBD);

                result.Object = ticketActualizado;
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Ticket no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al actualizar ticket: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result Delete(Long idTicket) {
        Result result = new Result();

        try {
            if (ticketRepository.existsById(idTicket)) {
                ticketRepository.deleteById(idTicket);

                result.Correct = true;
                result.StatusCode = 200;
                result.Object = true;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Ticket no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al eliminar ticket: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetByEstado(String estado) {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(ticketRepository.findByEstado(estado));
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al consultar tickets por estado: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetByPrioridad(String prioridad) {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(ticketRepository.findByPrioridad(prioridad));
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al consultar tickets por prioridad: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetByCreador(Long idUsuario) {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(ticketRepository.findByCreadorIdUsuario(idUsuario));
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al consultar tickets por creador: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetByAgente(Long idUsuario) {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(ticketRepository.findByAgenteIdUsuario(idUsuario));
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al consultar tickets por agente: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }
}