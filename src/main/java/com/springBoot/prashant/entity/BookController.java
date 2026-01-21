package com.springBoot.prashant.entity;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
//Controller     // use @ResponseBody  in case of controller annotation
@RestController    // use for rest APIs
public class BookController {

    @Autowired
    private BookServices bookServices;


// get all handler
    @RequestMapping( value = "/book",method = RequestMethod.GET)
//       @ResponseBody                  // in case of rest controller annotation not use and only Controller use so we use request body for get response
//    public List<Book> getBooks(){
//        return  this.bookServices.getAllBook();
//        // for checking Api go to postman and hit Get Api via local host.
//    }
    // with response status code // use ResponseEntity for get status code.
    @GetMapping("/book")
    public ResponseEntity<List<Book>> getBook(){
        List<Book> list = this.bookServices.getAllBook();
        if(list.size()<=0){
            log.info("Book book data API hits with zero data ");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        log.info(" SLF4j check with get API data with data ");
        return ResponseEntity.of(Optional.of(list));
    }

    @GetMapping("/book/{id}")
    public Book getBook(@PathVariable("id") int id){
        return this.bookServices.getBookByID(id);
    }

    // create Handler
    @PostMapping("/book")
    public Book addBook(@RequestBody Book book){
       Book b1 =this.bookServices.addBook(book);
        return b1;
    }

    @DeleteMapping("/book/{id}")
    public void DeleteBook(@PathVariable("id") int id){
        this.bookServices.deleteBook(id);
        System.out.println("deleted successfully ");

    }

    // update book handler
    @PutMapping("/book/{Id}")
    public Book updateBook(@RequestBody Book book,@PathVariable("Id") int bookId){
        this.bookServices.putBook(book,bookId);
        return book;

    }



















}
