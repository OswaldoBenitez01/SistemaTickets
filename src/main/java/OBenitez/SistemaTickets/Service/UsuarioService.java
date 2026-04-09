package OBenitez.SistemaTickets.Service;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.JPA.Usuario;
import OBenitez.SistemaTickets.Repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    public Result GetAll() {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(usuarioRepository.findAll());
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

    public Result GetById(Long idUsuario) {
        Result result = new Result();

        try {
            Optional<Usuario> usuarioDB = usuarioRepository.findById(idUsuario);

            if (usuarioDB.isPresent()) {
                result.Object = usuarioDB.get();
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Usuario no encontrado";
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

    public Result Add(Usuario usuario) {
        Result result = new Result();

        try {
            Usuario usuarioGuardado = usuarioRepository.save(usuario);

            result.Object = usuarioGuardado;
            result.Correct = true;
            result.StatusCode = 201;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al guardar usuario: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result Update(Long idUsuario, Usuario usuario) {
        Result result = new Result();

        try {
            Optional<Usuario> usuarioDB = usuarioRepository.findById(idUsuario);

            if (usuarioDB.isPresent()) {
                Usuario usuarioBD = usuarioDB.get();

                usuarioBD.setNombre(usuario.getNombre());
                usuarioBD.setEmail(usuario.getEmail());
                usuarioBD.setPassword(usuario.getPassword());
                usuarioBD.setRol(usuario.getRol());

                Usuario usuarioActualizado = usuarioRepository.save(usuarioBD);

                result.Object = usuarioActualizado;
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Usuario no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al actualizar usuario: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result Delete(Long idUsuario) {
        Result result = new Result();

        try {
            if (usuarioRepository.existsById(idUsuario)) {
                usuarioRepository.deleteById(idUsuario);

                result.Correct = true;
                result.StatusCode = 200;
                result.Object = true;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Usuario no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al eliminar usuario: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetByEmail(String email) {
        Result result = new Result();

        try {
            Optional<Usuario> usuarioDB = usuarioRepository.findByEmail(email);

            if (usuarioDB.isPresent()) {
                result.Object = usuarioDB.get();
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Usuario no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al consultar usuario por email: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }
}