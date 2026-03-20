package com.Library.Library.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(nullable = false)
    String studentName;

    @Column(nullable = false)
    String studentId;

    @Column(nullable = false)
    String branch;

    @Column(nullable = false)
    String bookName;

    @Column(nullable = false, unique = true)
    String bookId;

    @Column(nullable = false)
    String issueDate;

    @Column(nullable = false)
    String returnDate;

    String phone;

}

