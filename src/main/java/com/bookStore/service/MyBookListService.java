package com.bookStore.service;

import com.bookStore.models.MyBookList;
import com.bookStore.repository.MyBookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyBookListService {
    @Autowired
    private MyBookRepo mybook;
    public void saveMyBooks(MyBookList book){
        mybook.save(book);

        }

    public List<MyBookList> getMyBooks() {
        return mybook.findAll();
    }

    public void deleteById(int id){
        mybook.deleteById(id);
    }
}
