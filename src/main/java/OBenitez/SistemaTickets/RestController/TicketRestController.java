package OBenitez.SistemaTickets.RestController;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.JPA.Ticket;
import OBenitez.SistemaTickets.Service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ticket")
public class TicketRestController {
    
    private final TicketService ticketService;

    public TicketRestController(TicketService ticketService) {
        this.ticketService = ticketService;
    }
    
    @GetMapping
    public ResponseEntity<?> getAll() {
        Result result = ticketService.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/{idTicket}")
    public ResponseEntity<?> getById(@PathVariable Long idTicket) {
        Result result = ticketService.GetById(idTicket);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @PostMapping
    public ResponseEntity<?> add(@RequestBody Ticket ticket) {
        Result result = ticketService.Add(ticket);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @PutMapping("/{idTicket}")
    public ResponseEntity<?> update(@PathVariable Long idTicket, @RequestBody Ticket ticket) {
        Result result = ticketService.Update(idTicket, ticket);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @DeleteMapping("/{idTicket}")
    public ResponseEntity<?> delete(@PathVariable Long idTicket) {
        Result result = ticketService.Delete(idTicket);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/estado/{estado}")
    public ResponseEntity<?> getByEstado(@PathVariable String estado) {
        Result result = ticketService.GetByEstado(estado);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/prioridad/{prioridad}")
    public ResponseEntity<?> getByPrioridad(@PathVariable String prioridad) {
        Result result = ticketService.GetByPrioridad(prioridad);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/creador/{idUsuario}")
    public ResponseEntity<?> getByCreador(@PathVariable Long idUsuario) {
        Result result = ticketService.GetByCreador(idUsuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/agente/{idUsuario}")
    public ResponseEntity<?> getByAgente(@PathVariable Long idUsuario) {
        Result result = ticketService.GetByAgente(idUsuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
}