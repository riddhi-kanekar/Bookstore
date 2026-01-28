package com.bookStore.repository;

import com.bookStore.models.MyBookList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyBookRepo extends JpaRepository<MyBookList,Integer> {
}
