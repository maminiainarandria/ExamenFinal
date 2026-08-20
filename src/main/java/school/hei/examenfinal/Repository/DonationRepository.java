package school.hei.examenfinal.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DonationRepository {

    private final JdbcTemplate jdbcTemplate;

    public DonationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(String cashflowId, String comment) {
        return jdbcTemplate.update(
                "INSERT INTO donation (id, comment) VALUES (?, ?)",
                cashflowId, comment
        );
    }
}