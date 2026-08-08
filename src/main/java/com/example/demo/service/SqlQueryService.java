package com.example.demo.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SqlQueryService {

    private final JdbcTemplate jdbcTemplate;

    public SqlQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Map<String,Object>> executeQuery(String sql) {

        // Security check
        String query = sql.toLowerCase();

        if(!query.startsWith("select")) {
            throw new RuntimeException("Only SELECT queries are allowed");
        }

        return jdbcTemplate.queryForList(sql);
    }
}