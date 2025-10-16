package in.dk.Controller;
import org.springframework.web.bind.annotation.*;

import in.dk.Entity.Book;
import in.dk.Repository.BookRepository;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/recommend")
public class RecommendationController {

    private final BookRepository repo;

    public RecommendationController(BookRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/category/{category}")
    public List<Book> recommendByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/rating/{rating}")
    public List<Book> recommendByRating(@PathVariable double rating) {
        return repo.findByRatingGreaterThanEqual(rating);
    }

    @GetMapping("/random")
    public Book randomBook() {
        List<Book> allBooks = repo.findAll();
        if (allBooks.isEmpty()) return null;
        Random r = new Random();
        return allBooks.get(r.nextInt(allBooks.size()));
    }
}
