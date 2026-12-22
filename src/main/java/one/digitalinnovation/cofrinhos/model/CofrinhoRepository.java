package one.digitalinnovation.cofrinhos.model;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CofrinhoRepository extends CrudRepository<Cofrinho, Long> {
}
