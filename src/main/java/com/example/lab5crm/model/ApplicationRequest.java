package com.example.lab5crm.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "application_requests")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplicationRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private String courseName;
    @Column(length = 2000)
    private String commentary;
    private String phone;
    private boolean handled = false;
    private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne
    @JoinColumn(name = "operator_id")
    private Operator operator;
    @ManyToMany
    @JoinTable(name = "request_courses",
        joinColumns = @JoinColumn(name = "request_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id"))
    private Set<Course> courses = new HashSet<>();
}
