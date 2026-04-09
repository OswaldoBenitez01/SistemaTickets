package OBenitez.SistemaTickets.RestController;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.Service.RolService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rol")
public class RolRestController {
    
    private final RolService rolService;

    public RolRestController(RolService rolService) {
        this.rolService = rolService;
    }
    
    @GetMapping
    public ResponseEntity<?> getAll() {
        Result result = rolService.GetAll();
        return ResponseEntity.status(result.StatusCode).body(result);
    }
}