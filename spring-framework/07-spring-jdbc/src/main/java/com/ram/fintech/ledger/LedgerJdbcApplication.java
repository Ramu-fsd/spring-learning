package com.ram.fintech.ledger;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.math.BigDecimal;

public class LedgerJdbcApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(LedgerJdbcConfiguration.class)) {
            var repository = context.getBean(LedgerAccountRepository.class);
            repository.createSchema();
            repository.save(new LedgerAccount("ACC-1001", new BigDecimal("25000.00"), "INR"));
            System.out.println(repository.findById("ACC-1001").orElseThrow());
        }
    }
}

@Configuration
class LedgerJdbcConfiguration {
    @Bean
    DataSource dataSource() {
        var dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl("jdbc:h2:mem:ledger;DB_CLOSE_DELAY=-1");
        dataSource.setUsername("sa");
        dataSource.setPassword("");
        return dataSource;
    }

    @Bean
    JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    LedgerAccountRepository ledgerAccountRepository(JdbcTemplate jdbcTemplate) {
        return new LedgerAccountRepository(jdbcTemplate);
    }
}

record LedgerAccount(String accountId, BigDecimal balance, String currency) {}

class LedgerAccountRepository {
    private final JdbcTemplate jdbc;

    LedgerAccountRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    void createSchema() {
        jdbc.execute("CREATE TABLE IF NOT EXISTS ledger_account (account_id VARCHAR(40) PRIMARY KEY, balance DECIMAL(19,2), currency VARCHAR(3))");
    }

    void save(LedgerAccount account) {
        jdbc.update("MERGE INTO ledger_account (account_id, balance, currency) KEY(account_id) VALUES (?, ?, ?)",
                account.accountId(), account.balance(), account.currency());
    }

    java.util.Optional<LedgerAccount> findById(String accountId) {
        return jdbc.query("SELECT account_id, balance, currency FROM ledger_account WHERE account_id = ?",
                (rs, rowNum) -> new LedgerAccount(rs.getString("account_id"),
                        rs.getBigDecimal("balance"), rs.getString("currency")), accountId)
                .stream().findFirst();
    }
}
