package io.github.jhipster.sample.repository;

import com.azure.spring.data.cosmos.repository.CosmosRepository;
import io.github.jhipster.sample.domain.Operation;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

/**
 * Spring Data Cosmos repository for the Operation entity.
 * Note: Operations are typically embedded in BankAccount documents,
 * but this repository can be used for standalone operations if needed.
 */
@Repository
public interface OperationRepository extends CosmosRepository<Operation, String> {
    default Optional<Operation> findOneWithEagerRelationships(String id) {
        return this.findById(id);
    }

    default List<Operation> findAllWithEagerRelationships() {
        return (List<Operation>) this.findAll();
    }

    default Page<Operation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAll(pageable);
    }
}
