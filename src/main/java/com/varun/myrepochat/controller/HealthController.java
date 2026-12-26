package com.varun.myrepochat.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    HealthController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/health")
    public Map<String, Object> health(){
        String postgres = jdbcTemplate.queryForObject("SELECT version()", String.class);
        String vector = jdbcTemplate.queryForObject("SELECT extversion FROM pg_extension WHERE extname = 'vector'", String.class);
        Long notes = jdbcTemplate.queryForObject("SELECT count(*) FROM test_note", Long.class);

        return Map.of("status", "UP",
                      "postgres", postgres,
                      "pgvector", vector,
                       "testnotes", notes
                );
    }

}
