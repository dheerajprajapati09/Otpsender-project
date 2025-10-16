package in.dk.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import in.dk.Entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByCategory(String category);
    List<Book> findByRatingGreaterThanEqual(double rating);
}

	