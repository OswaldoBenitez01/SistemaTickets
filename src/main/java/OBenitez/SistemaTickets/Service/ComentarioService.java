package OBenitez.SistemaTickets.Service;

import OBenitez.SistemaTickets.DTO.Result;
import OBenitez.SistemaTickets.JPA.Comentario;
import OBenitez.SistemaTickets.Repository.ComentarioRepository;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ComentarioService {
    
    private final ComentarioRepository comentarioRepository;

    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }
    
    public Result GetAll() {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(comentarioRepository.findAll());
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

    public Result GetById(Long idComentario) {
        Result result = new Result();

        try {
            Optional<Comentario> optionalComentario = comentarioRepository.findById(idComentario);

            if (optionalComentario.isPresent()) {
                result.Object = optionalComentario.get();
                result.Correct = true;
                result.StatusCode = 200;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Comentario no encontrado";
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

    public Result Add(Comentario comentario) {
        Result result = new Result();

        try {
            Comentario comentarioGuardado = comentarioRepository.save(comentario);

            result.Object = comentarioGuardado;
            result.Correct = true;
            result.StatusCode = 201;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al guardar comentario: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result Delete(Long idComentario) {
        Result result = new Result();

        try {
            if (comentarioRepository.existsById(idComentario)) {
                comentarioRepository.deleteById(idComentario);

                result.Correct = true;
                result.StatusCode = 200;
                result.Object = true;
            } else {
                result.Correct = false;
                result.ErrorMessage = "Comentario no encontrado";
                result.StatusCode = 404;
            }
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al eliminar comentario: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }

    public Result GetByTicket(Long idTicket) {
        Result result = new Result();

        try {
            result.Objects = new ArrayList<>(comentarioRepository.findByTicket_IdTicket(idTicket));
            result.Correct = true;
            result.StatusCode = 200;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = "Error al consultar comentarios por ticket: " + ex.getLocalizedMessage();
            result.ex = ex;
            result.StatusCode = 500;
        }

        return result;
    }
}