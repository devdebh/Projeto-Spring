package dio.santander.lab_padroes_projeto_spring.model;

import org.apache.juli.logging.Log;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends CrudRepository<Cliente, Log> {

    Optional<Cliente> findById(Long id);

    void deleteById(Long id);
}
