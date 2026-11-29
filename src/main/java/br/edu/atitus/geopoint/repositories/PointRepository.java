package br.edu.atitus.geopoint.repositories;

import br.edu.atitus.geopoint.entities.PointEntity;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

public class PointRepository {
    private final JdbcTemplate jdbcTemplate;

    public PointRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<PointEntity> rowMapper = (rs, rowNum) -> {
        PointEntity point = new PointEntity();
        point.setId(rs.getObject("id", UUID.class));
        point.setName(rs.getString("name"));
        point.setDescription(rs.getString("description"));
        point.setLatitude(rs.getBigDecimal("latitude"));
        point.setLongitude(rs.getBigDecimal("longitude"));
        return point;
    };

    public PointEntity insert(PointEntity point) {
        String sql = """
                INSERT INTO points (id, name, description, latitude, longitude)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql, point.getId(), point.getName(), point.getDescription(),
                point.getLatitude(), point.getLongitude());
        return point;
    }

    public List<PointEntity> findAll() {
        String sql = """
                SELECT id, name, description, latitude, longitude
                FROM points
                ORDER BY name
                """;
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<PointEntity> findById(UUID id) {
        String sql = """
                SELECT id, name, description, latitude, longitude
                FROM points
                WHERE id = ?
                """;
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql, rowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public PointEntity update(PointEntity point) {
        String sql = """
                UPDATE points
                SET name = ?, description = ?, latitude = ?, longitude = ?
                WHERE id = ?
                """;
        int count = jdbcTemplate.update(sql, point.getName(), point.getDescription(),
                point.getLatitude(), point.getLongitude(), point.getId());
        if (count == 0) {
            throw new NoSuchElementException("Ponto não localizado com o ID: " + point.getId());
        }
        return point;
    }

    public boolean deleteById(UUID id) {
        return jdbcTemplate.update("DELETE FROM points WHERE id = ?", id) > 0;
    }
}
