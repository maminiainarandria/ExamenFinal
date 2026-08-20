package school.hei.examenfinal.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<UserRow> rowMapper = (rs, rowNum) -> new UserRow(
            rs.getString("id"),
            rs.getString("ref"),
            rs.getString("first_name"),
            rs.getString("last_name"),
            rs.getString("email"),
            rs.getString("phone")
    );

    public List<UserRow> findAll() {
        return jdbcTemplate.query("SELECT * FROM users", rowMapper);
    }

    public UserRow findById(String id) {
        return jdbcTemplate.queryForObject("SELECT * FROM users WHERE id = ?", rowMapper, id);
    }

    public int save(String id, String ref, String firstName, String lastName, String email, String phone) {
        return jdbcTemplate.update(
                "INSERT INTO users (id, ref, first_name, last_name, email, phone) VALUES (?, ?, ?, ?, ?, ?)",
                id, ref, firstName, lastName, email, phone
        );
    }

    public record UserRow(String id, String ref, String firstName, String lastName, String email, String phone) {}
}