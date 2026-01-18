package com.example.Crud_demo.controller;

import com.example.Crud_demo.model.Book;
import com.example.Crud_demo.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class BookController {

    @Autowired
    private BookRepo bookRepo;

    @GetMapping("/getAllBook")
    public ResponseEntity<List<Book>> getAllBook()
    {

        try
        {
            List<Book> bookList=new ArrayList<>();
            bookRepo.findAll().forEach(bookList::add);
            if(bookList.isEmpty())
            {
                return  new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(bookList,HttpStatus.OK);
        }catch (Exception ex)
        {
            return new ResponseEntity<List<Book>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getBookById/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id)
    {
            Optional<Book> bookdata=bookRepo.findById(id);
            if(bookdata.isPresent())
            {
                return  new ResponseEntity<>(bookdata.get(),HttpStatus.OK);
            }
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book)
    {
        Book bookObj=bookRepo.save(book);
        return new ResponseEntity<>(bookObj,HttpStatus.OK);
    }

    @PostMapping("/updateBookById/{id}")
    public ResponseEntity<Book> updateBookById(@PathVariable Long id, @RequestBody Book newBookData)
    {
    Optional<Book> oldBookdata=bookRepo.findById(id);
    if(oldBookdata.isPresent())
    {
        Book updateBookData=oldBookdata.get();
        updateBookData.setTitle(newBookData.getTitle());
        updateBookData.setAuthor(newBookData.getAuthor());

        Book bookObj=bookRepo.save(updateBookData);
        return  new ResponseEntity<>(HttpStatus.OK);


    }

        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/deleteBookById/{id}")
    public ResponseEntity<HttpStatus> deleteBookById(@PathVariable Long id)
    {
        bookRepo.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
