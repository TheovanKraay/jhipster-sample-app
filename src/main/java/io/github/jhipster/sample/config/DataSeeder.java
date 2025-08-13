package io.github.jhipster.sample.config;

import io.github.jhipster.sample.domain.Authority;
import io.github.jhipster.sample.domain.BankAccount;
import io.github.jhipster.sample.domain.Label;
import io.github.jhipster.sample.domain.Operation;
import io.github.jhipster.sample.domain.User;
import io.github.jhipster.sample.repository.AuthorityRepository;
import io.github.jhipster.sample.repository.BankAccountRepository;
import io.github.jhipster.sample.repository.LabelRepository;
import io.github.jhipster.sample.repository.UserRepository;
import io.github.jhipster.sample.security.AuthoritiesConstants;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Component to seed initial data into Cosmos DB.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final BankAccountRepository bankAccountRepository;
    private final LabelRepository labelRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(
        UserRepository userRepository,
        AuthorityRepository authorityRepository,
        BankAccountRepository bankAccountRepository,
        LabelRepository labelRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.authorityRepository = authorityRepository;
        this.bankAccountRepository = bankAccountRepository;
        this.labelRepository = labelRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Starting data seeding...");

        // Seed authorities
        seedAuthorities();

        // Seed users
        String adminUserId = seedUsers();

        // Seed labels
        seedLabels();

        // Seed bank accounts and operations
        seedBankAccountsAndOperations(adminUserId);

        log.info("Data seeding completed.");
    }

    private void seedAuthorities() {
        if (authorityRepository.count() == 0) {
            log.info("Seeding authorities...");

            Authority adminAuth = new Authority();
            adminAuth.setName(AuthoritiesConstants.ADMIN);
            adminAuth.setIsPersisted();
            authorityRepository.save(adminAuth);

            Authority userAuth = new Authority();
            userAuth.setName(AuthoritiesConstants.USER);
            userAuth.setIsPersisted();
            authorityRepository.save(userAuth);

            log.info("Seeded {} authorities", 2);
        }
    }

    private String seedUsers() {
        if (userRepository.count() == 0) {
            log.info("Seeding users...");

            // Create admin user
            User admin = new User();
            admin.setId(UUID.randomUUID().toString());
            admin.setLogin("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setFirstName("Administrator");
            admin.setLastName("Admin");
            admin.setEmail("admin@localhost");
            admin.setActivated(true);
            admin.setLangKey("en");
            admin.setCreatedBy("system");
            admin.setCreatedDate(Instant.now());

            Set<String> adminAuthorities = new HashSet<>();
            adminAuthorities.add(AuthoritiesConstants.ADMIN);
            adminAuthorities.add(AuthoritiesConstants.USER);
            admin.setAuthorities(adminAuthorities);

            User savedAdmin = userRepository.save(admin);

            // Create regular user
            User user = new User();
            user.setId(UUID.randomUUID().toString());
            user.setLogin("user");
            user.setPassword(passwordEncoder.encode("user"));
            user.setFirstName("Regular");
            user.setLastName("User");
            user.setEmail("user@localhost");
            user.setActivated(true);
            user.setLangKey("en");
            user.setCreatedBy("system");
            user.setCreatedDate(Instant.now());

            Set<String> userAuthorities = new HashSet<>();
            userAuthorities.add(AuthoritiesConstants.USER);
            user.setAuthorities(userAuthorities);

            userRepository.save(user);

            log.info("Seeded {} users", 2);
            return savedAdmin.getId();
        }
        // Return existing admin user ID
        return userRepository.findOneByLogin("admin").map(User::getId).orElse(null);
    }

    private void seedLabels() {
        if (labelRepository.count() == 0) {
            log.info("Seeding labels...");

            String[] labelNames = { "Personal", "Business", "Food", "Entertainment", "Travel", "Shopping" };

            for (String labelName : labelNames) {
                Label label = new Label();
                label.setId(UUID.randomUUID().toString());
                label.setLabel(labelName);
                labelRepository.save(label);
            }

            log.info("Seeded {} labels", labelNames.length);
        }
    }

    private void seedBankAccountsAndOperations(String userId) {
        if (bankAccountRepository.count() == 0 && userId != null) {
            log.info("Seeding bank accounts and operations...");

            // Create checking account
            BankAccount checkingAccount = new BankAccount();
            checkingAccount.setId(UUID.randomUUID().toString());
            checkingAccount.setName("Main Checking Account");
            checkingAccount.setBalance(1500.00);
            checkingAccount.setUserId(userId);

            // Add some operations to checking account
            Operation op1 = new Operation();
            op1.setId(UUID.randomUUID().toString());
            op1.setDate(Instant.now().minusSeconds(86400 * 5)); // 5 days ago
            op1.setDescription("Salary deposit");
            op1.setAmount(2000.00);
            op1.getLabels().add("Business");

            Operation op2 = new Operation();
            op2.setId(UUID.randomUUID().toString());
            op2.setDate(Instant.now().minusSeconds(86400 * 3)); // 3 days ago
            op2.setDescription("Grocery shopping");
            op2.setAmount(-150.00);
            op2.getLabels().add("Food");
            op2.getLabels().add("Personal");

            Operation op3 = new Operation();
            op3.setId(UUID.randomUUID().toString());
            op3.setDate(Instant.now().minusSeconds(86400)); // 1 day ago
            op3.setDescription("Gas station");
            op3.setAmount(-60.00);
            op3.getLabels().add("Travel");

            checkingAccount.getOperations().add(op1);
            checkingAccount.getOperations().add(op2);
            checkingAccount.getOperations().add(op3);

            bankAccountRepository.save(checkingAccount);

            // Create savings account
            BankAccount savingsAccount = new BankAccount();
            savingsAccount.setId(UUID.randomUUID().toString());
            savingsAccount.setName("Emergency Savings");
            savingsAccount.setBalance(5000.00);
            savingsAccount.setUserId(userId);

            Operation op4 = new Operation();
            op4.setId(UUID.randomUUID().toString());
            op4.setDate(Instant.now().minusSeconds(86400 * 10)); // 10 days ago
            op4.setDescription("Monthly savings transfer");
            op4.setAmount(500.00);
            op4.getLabels().add("Personal");

            savingsAccount.getOperations().add(op4);

            bankAccountRepository.save(savingsAccount);

            log.info("Seeded {} bank accounts with operations", 2);
        }
    }
}
