package com.bookstore.repository;
import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
	List<Book> findByCategory_Name(String name);

}
 