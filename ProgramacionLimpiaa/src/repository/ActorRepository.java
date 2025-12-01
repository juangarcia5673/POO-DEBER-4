
package repository;

import java.util.List;
import java.util.Optional;
import domain.Actor;

public interface ActorRepository {
    List<Actor> findAll();
    Optional<Actor> findById(String id);
}