package com.Library.Library.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String studentName;

    String studentId;

    String branch;

    String bookName;

    String bookId;

    String issueDate;

    String returnDate;

    String phone;

}