package OBenitez.SistemaTickets.Service;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.Repository.RolRepository;
import java.util.ArrayList;
import org.springframework.stereotype.Service;

@Service
public class RolService {
    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }
    
    public Result GetAll() {
    Result result = new Result();

    try {
        result.Objects = new ArrayList<>(rolRepository.findAll());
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
}
