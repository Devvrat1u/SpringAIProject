package com.springai.springaifirstproject.NaturalQuery;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sql")
public class SqlController {

    private final SqlService sqlService;

    public SqlController(SqlService sqlService) {
        this.sqlService = sqlService;
    }

    @PostMapping("/generate")
    public SqlResponse generateSql(
            @RequestBody SqlRequest request) {

        return sqlService.generateSql(
                request.databaseType(),
                request.schema(),
                request.question()
        );
    }
}