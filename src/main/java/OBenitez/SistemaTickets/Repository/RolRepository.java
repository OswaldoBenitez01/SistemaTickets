
package OBenitez.SistemaTickets.Repository;

import OBenitez.SistemaTickets.JPA.Rol;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Long>{
    Optional<Rol> findByNombre(String nombre);
}
