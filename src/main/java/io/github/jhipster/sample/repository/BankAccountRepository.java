package io.github.jhipster.sample.repository;

import com.azure.spring.data.cosmos.repository.CosmosRepository;
import com.azure.spring.data.cosmos.repository.Query;
import io.github.jhipster.sample.domain.BankAccount;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data Cosmos repository for the BankAccount entity.
 */
@Repository
public interface BankAccountRepository extends CosmosRepository<BankAccount, String> {
    @Query("SELECT * FROM bankaccounts b WHERE b.userId = @userId")
    List<BankAccount> findByUserId(@Param("userId") String userId);

    default Optional<BankAccount> findOneWithEagerRelationships(String id) {
        return this.findById(id);
    }

    default List<BankAccount> findAllWithEagerRelationships() {
        return StreamSupport.stream(this.findAll().spliterator(), false).collect(Collectors.toList());
    }

    default Page<BankAccount> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAll(pageable);
    }
}
