package com.springai.springaifirstproject.NaturalQuery;

public record SqlRequest (
        String databaseType,
        String schema,
        String question
){
}
