package school.hei.examenfinal.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ExpenseRepository {

    private final JdbcTemplate jdbcTemplate;

    public ExpenseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(String cashflowId, String reason, String frequency) {
        return jdbcTemplate.update(
                "INSERT INTO expense (id, reason, frequency) VALUES (?, ?, ?)",
                cashflowId, reason, frequency
        );
    }
}