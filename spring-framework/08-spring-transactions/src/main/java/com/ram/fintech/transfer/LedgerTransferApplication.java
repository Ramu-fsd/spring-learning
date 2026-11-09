package com.ram.fintech.transfer;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import javax.sql.DataSource;
import java.math.BigDecimal;

public class LedgerTransferApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(TransferConfiguration.class)) {
            var service = context.getBean(LedgerTransferService.class);
            service.createSchemaAndSeed();
            service.transfer("ACC-A", "ACC-B", new BigDecimal("250.00"));
            System.out.println(service.balance("ACC-A") + " / " + service.balance("ACC-B"));
        }
    }
}

@Configuration
class TransferConfiguration {
    @Bean
    DataSource dataSource() {
        var ds = new DriverManagerDataSource();
        ds.setDriverClassName("org.h2.Driver");
        ds.setUrl("jdbc:h2:mem:transfer;DB_CLOSE_DELAY=-1");
        ds.setUsername("sa");
        ds.setPassword("");
        return ds;
    }

    @Bean
    JdbcTemplate jdbcTemplate(DataSource dataSource) { return new JdbcTemplate(dataSource); }

    @Bean
    PlatformTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    LedgerTransferService ledgerTransferService(JdbcTemplate jdbc, PlatformTransactionManager manager) {
        return new LedgerTransferService(jdbc, new TransactionTemplate(manager));
    }
}

class LedgerTransferService {
    private final JdbcTemplate jdbc;
    private final TransactionTemplate transactions;

    LedgerTransferService(JdbcTemplate jdbc, TransactionTemplate transactions) {
        this.jdbc = jdbc;
        this.transactions = transactions;
    }

    void createSchemaAndSeed() {
        jdbc.execute("CREATE TABLE IF NOT EXISTS account_balance (account_id VARCHAR(40) PRIMARY KEY, balance DECIMAL(19,2) NOT NULL)");
        jdbc.update("MERGE INTO account_balance KEY(account_id) VALUES (?, ?)", "ACC-A", new BigDecimal("1000.00"));
        jdbc.update("MERGE INTO account_balance KEY(account_id) VALUES (?, ?)", "ACC-B", new BigDecimal("500.00"));
    }

    void transfer(String from, String to, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) throw new IllegalArgumentException("amount must be positive");
        transactions.executeWithoutResult(status -> {
            int debited = jdbc.update("UPDATE account_balance SET balance = balance - ? WHERE account_id = ? AND balance >= ?",
                    amount, from, amount);
            if (debited != 1) throw new IllegalStateException("Source account missing or insufficient funds");
            int credited = jdbc.update("UPDATE account_balance SET balance = balance + ? WHERE account_id = ?", amount, to);
            if (credited != 1) throw new IllegalStateException("Destination account not found");
        });
    }

    BigDecimal balance(String accountId) {
        return jdbc.queryForObject("SELECT balance FROM account_balance WHERE account_id = ?", BigDecimal.class, accountId);
    }
}
