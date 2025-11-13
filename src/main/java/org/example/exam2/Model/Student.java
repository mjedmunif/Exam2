package org.example.exam2.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "id must be not empty")
    private String id;

    @NotEmpty(message = "name must be not empty")
    private String name;

    @NotNull(message = "age must be not empty")
    private int age;

    @NotEmpty(message = "major must be not empty")
    private String major;
}
