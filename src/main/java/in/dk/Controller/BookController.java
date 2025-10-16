package in.dk.Controller;

import org.springframework.web.bind.annotation.*;

import in.dk.Entity.Book;
import in.dk.Repository.BookRepository;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookRepository repo;

    public BookController(BookRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Book add(@RequestBody Book book) {
        return repo.save(book);
    }

    @GetMapping
    public List<Book> getAll() {
        return repo.findAll();
    }

    @GetMapping("/category/{category}")
    public List<Book> byCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/rating/{rating}")
    public List<Book> byRating(@PathVariable double rating) {
        return repo.findByRatingGreaterThanEqual(rating);
    }
}
