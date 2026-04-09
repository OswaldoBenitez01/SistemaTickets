package OBenitez.SistemaTickets.RestController;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.JPA.Comentario;
import OBenitez.SistemaTickets.Service.ComentarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comentario")
public class ComentarioRestController {
    
    private final ComentarioService comentarioService;

    public ComentarioRestController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }
    
    @GetMapping
    public ResponseEntity<?> getAll() {
        Result result = comentarioService.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/{idComentario}")
    public ResponseEntity<?> getById(@PathVariable Long idComentario) {
        Result result = comentarioService.GetById(idComentario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @PostMapping
    public ResponseEntity<?> add(@RequestBody Comentario comentario) {
        Result result = comentarioService.Add(comentario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @DeleteMapping("/{idComentario}")
    public ResponseEntity<?> delete(@PathVariable Long idComentario) {
        Result result = comentarioService.Delete(idComentario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/ticket/{idTicket}")
    public ResponseEntity<?> getByTicket(@PathVariable Long idTicket) {
        Result result = comentarioService.GetByTicket(idTicket);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
}