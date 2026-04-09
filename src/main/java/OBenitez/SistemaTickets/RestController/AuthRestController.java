package OBenitez.SistemaTickets.RestController;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.DTO.UsuarioLoginDTO;
import OBenitez.SistemaTickets.Service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {
    
    private final AuthService authService;

    public AuthRestController(AuthService authService) {
        this.authService = authService;
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioLoginDTO usuarioLoginDTO) {
        Result result = authService.Login(usuarioLoginDTO);
        return ResponseEntity.status(result.StatusCode).body(result);
    }
}