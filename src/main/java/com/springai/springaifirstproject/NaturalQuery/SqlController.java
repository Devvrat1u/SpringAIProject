package com.springai.springaifirstproject.NaturalQuery;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/sql")
public class SqlController {

    private final SqlService sqlService;

    public SqlController(SqlService sqlService) {
        this.sqlService = sqlService;
    }

    @GetMapping("/show")
    public String home() {
        return "sql-query";
    }

    @PostMapping("/generate")
    @ResponseBody
    public SqlResponse generateSql(
            @RequestBody SqlRequest request) {

        return sqlService.generateSql(
                request.databaseType(),
                request.schema(),
                request.question()
        );
    }
}