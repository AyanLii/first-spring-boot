package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController

public class FirstSpring {
    private final List<String> books = List.of(
            "The Murder of Roger Ackroyd",
            "The Secret Adversary",
            "The murder on the Links",
            "The ABC murders",
            "Crime and Punishment",
            "War and Piece"
    );

    @GetMapping ("/books")
    public List<String> getAllBooks (){
        return books;
    }

    @GetMapping ("/books/count")
    public String countBooks () {
        return "In library" + books.size() + " books" ;
    }

}