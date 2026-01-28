package com.bookStore.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="MyBooks")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyBookList {
    @Id
    public int id;

    @Column(nullable = false)
    public String name;
    @Column(nullable = false)
    public String author;
    @Column(nullable = false)
    public String price;
}
