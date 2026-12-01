
package com.example.D9.Controller;

import java.util.ArrayList;
import com.example.D9.Model.Book;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    ArrayList<Book> books = new ArrayList<>();

    @GetMapping
    public ArrayList<Book> getAllBooks() {
        return books;
    }

    @GetMapping("/{id}")
    public String getBookById(@PathVariable int id) {
        for (Book b : books) {
            if (b.getBookID() == id) {
                return b.toString();
            }
        }
        return "Book ID not found!";
    }

    @GetMapping("/search")
    public ArrayList<Book> searchByAuthor(@RequestParam String author) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                result.add(b);
            }
        }
        return result;
    }

    @PostMapping
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book Added Successfully!";
    }

    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book book) {
        for (Book b : books) {
            if (b.getBookID() == id) {
                b.setTitle(book.getTitle());
                b.setAuthor(book.getAuthor());
                b.setPrice(book.getPrice());
                return "Book Updated Successfully!";
            }
        }
        return "Book ID not found!";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        for (Book b : books) {
            if (b.getBookID() == id) {
                books.remove(b);
                return "Book Deleted Successfully!";
            }
        }
        return "Book ID not found!";
    }
}
