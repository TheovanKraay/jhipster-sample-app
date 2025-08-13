package io.github.jhipster.sample.repository;

import com.azure.spring.data.cosmos.repository.CosmosRepository;
import io.github.jhipster.sample.domain.Authority;
import org.springframework.stereotype.Repository;

/**
 * Spring Data Cosmos repository for the Authority entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AuthorityRepository extends CosmosRepository<Authority, String> {}
