
package OBenitez.SistemaTickets.Repository;

import OBenitez.SistemaTickets.JPA.Ticket;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TicketRepository extends JpaRepository<Ticket, Long>{
    List<Ticket> findByEstado(String estado);
    List<Ticket> findByPrioridad(String prioridad);
    List<Ticket> findByCreadorIdUsuario(Long idUsuario);
    List<Ticket> findByAgenteIdUsuario(Long idUsuario);
}
