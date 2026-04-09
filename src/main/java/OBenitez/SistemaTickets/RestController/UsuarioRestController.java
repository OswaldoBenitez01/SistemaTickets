package OBenitez.SistemaTickets.RestController;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.JPA.Usuario;
import OBenitez.SistemaTickets.Service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioRestController {
    
    private final UsuarioService usuarioService;

    public UsuarioRestController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    @GetMapping
    public ResponseEntity<?> getAll() {
        Result result = usuarioService.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @GetMapping("/{idUsuario}")
    public ResponseEntity<?> getById(@PathVariable Long idUsuario) {
        Result result = usuarioService.GetById(idUsuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
        
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email) {
        Result result = usuarioService.GetByEmail(email);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @PostMapping
    public ResponseEntity<?> add(@RequestBody Usuario usuario) {
        Result result = usuarioService.Add(usuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @PutMapping("/{idUsuario}")
    public ResponseEntity<?> update(@PathVariable Long idUsuario, @RequestBody Usuario usuario) {
        Result result = usuarioService.Update(idUsuario, usuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
    
    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<?> delete(@PathVariable Long idUsuario) {
        Result result = usuarioService.Delete(idUsuario);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
}