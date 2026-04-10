package raffaele.u5d5.repositoris;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raffaele.u5d5.entities.Edificio;
@Repository
public interface EdificioRepository extends JpaRepository<Edificio,Long> {
}
