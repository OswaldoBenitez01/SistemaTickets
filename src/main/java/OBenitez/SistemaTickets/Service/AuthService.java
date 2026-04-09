package OBenitez.SistemaTickets.Service;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.DTO.UsuarioLoginDTO;
import OBenitez.SistemaTickets.JPA.Usuario;
import OBenitez.SistemaTickets.Repository.UsuarioRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    public Result Login(UsuarioLoginDTO usuarioLoginDTO) {
        Result result = new Result();

        try {
            Optional<Usuario> usuarioDB = usuarioRepository.findByEmailAndPassword(
                    usuarioLoginDTO.getEmail(),
                    usuarioLoginDTO.getPassword()
            );

            if (usuarioDB.isPresent()) {
                result.Object = usuarioDB.get();
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Credenciales incorrectas";
                result.StatusCode = 401;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al iniciar sesión: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }
}
