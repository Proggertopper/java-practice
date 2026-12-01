package com.darkset.jdbcPracticeWithConnectionAndQueries;

public record Customer(
        int id,
        String fullName,
        String email,
        String city
) {
}
