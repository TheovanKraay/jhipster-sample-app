package io.github.jhipster.sample.repository;

import com.azure.spring.data.cosmos.repository.CosmosRepository;
import com.azure.spring.data.cosmos.repository.Query;
import io.github.jhipster.sample.domain.User;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data Cosmos repository for the {@link User} entity.
 */
@Repository
public interface UserRepository extends CosmosRepository<User, String> {
    String USERS_BY_LOGIN_CACHE = "usersByLogin";

    String USERS_BY_EMAIL_CACHE = "usersByEmail";

    Optional<User> findOneByActivationKey(String activationKey);

    @Query("SELECT * FROM users u WHERE u.activated = false AND u.activationKey != null AND u.createdDate < @dateTime")
    List<User> findAllByActivatedIsFalseAndActivationKeyIsNotNullAndCreatedDateBefore(@Param("dateTime") Instant dateTime);

    Optional<User> findOneByResetKey(String resetKey);

    @Query("SELECT * FROM users u WHERE UPPER(u.email) = UPPER(@email)")
    Optional<User> findOneByEmailIgnoreCase(@Param("email") String email);

    @Cacheable(cacheNames = USERS_BY_LOGIN_CACHE, unless = "#result == null")
    Optional<User> findOneByLogin(String login);

    @Cacheable(cacheNames = USERS_BY_LOGIN_CACHE, unless = "#result == null")
    Optional<User> findOneWithAuthoritiesByLogin(String login);

    @Cacheable(cacheNames = USERS_BY_EMAIL_CACHE, unless = "#result == null")
    @Query("SELECT * FROM users u WHERE UPPER(u.email) = UPPER(@email)")
    Optional<User> findOneWithAuthoritiesByEmailIgnoreCase(@Param("email") String email);

    @Query("SELECT * FROM users u WHERE u.activated = true")
    Page<User> findAllByIdNotNullAndActivatedIsTrue(Pageable pageable);
}
