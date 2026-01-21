package com.springBoot.prashant.entity;
import groovy.util.logging.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookServices {

    private static List<Book> list1 = new ArrayList<>();

    static {
        list1.add(new Book(12, "java Book  ", "xyz"));
        list1.add(new Book(13, "python book", "PQR"));
        list1.add(new Book(14, "C++ book", "EFG"));
    }

    // get all books
    public List<Book> getAllBook() {

        return list1;


    }

    // get single book by id

    public Book getBookByID(int id) {
        Book book = null;
        book = list1.stream().filter(e -> e.getId() == id).findFirst().get();
        return book;

    }

    // adding the Book
    public Book addBook(Book b) {
        list1.add(b);
        return b;
    }

    public void deleteBook(int id) {
        list1 = list1.stream().filter(book -> {
            if (book.getId() != id) {
                return true;

            } else {
                return false;
            }
        }).collect(Collectors.toList());
    }

    public void putBook(Book book ,int id){

        list1 = list1.stream().map(b-> {
            if(b.getId()==id)
            {
                b.setTitle(book.getTitle());
                b.setAuthor(book.getAuthor());
            }
            return  b;
        }).collect(Collectors.toList());

    }
}







