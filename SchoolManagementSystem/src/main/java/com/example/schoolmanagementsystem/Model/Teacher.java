package com.example.schoolmanagementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name can not be empty")
    @Size(min = 3, max = 30, message = "name must be at least 3 and at most 30 characters long")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotNull(message = "age can not be empty")
    @Positive(message = "must be a valid age value (positive integer)")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "email can not be empty")
    @Email(message = "must be a valid email")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @NotNull(message = "salary can not be empty")
    @Positive(message = "must be a valid salary (positive numeric value)")
    @Column(columnDefinition = "double not null")
    private Double salary;

    @OneToOne(cascade = CascadeType.ALL,mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "teacher")
    private Set<Course>courses;
}
