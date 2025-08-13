package io.github.jhipster.sample.repository;

import com.azure.spring.data.cosmos.repository.CosmosRepository;
import io.github.jhipster.sample.domain.Label;
import org.springframework.stereotype.Repository;

/**
 * Spring Data Cosmos repository for the Label entity.
 */
@SuppressWarnings("unused")
@Repository
public interface LabelRepository extends CosmosRepository<Label, String> {}
