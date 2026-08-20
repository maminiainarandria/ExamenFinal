package school.hei.examenfinal.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;

@Repository
public class CashflowRepository {

    private final JdbcTemplate jdbcTemplate;

    public CashflowRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(String id, Instant createdAt, BigDecimal amount, String userId) {
        return jdbcTemplate.update(
                "INSERT INTO cashflow (id, created_at, amount, user_id) VALUES (?, ?, ?, ?)",
                id, createdAt, amount, userId
        );
    }

    public BigDecimal getTotalDonations() {
        String sql = """
            SELECT COALESCE(SUM(c.amount), 0)
            FROM cashflow c
            JOIN donation d ON d.id = c.id
            """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class);
    }

    public BigDecimal getTotalExpenses() {
        String sql = """
            SELECT COALESCE(SUM(c.amount), 0)
            FROM cashflow c
            JOIN expense e ON e.id = c.id
            """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class);
    }
}