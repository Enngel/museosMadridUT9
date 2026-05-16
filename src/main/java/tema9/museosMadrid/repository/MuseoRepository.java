package tema9.museosMadrid.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import tema9.museosMadrid.model.Museo;

import java.util.List;

public interface MuseoRepository extends MongoRepository<Museo, String> {

    List<Museo> findByTitleContainingIgnoreCase(String titulo);
}
