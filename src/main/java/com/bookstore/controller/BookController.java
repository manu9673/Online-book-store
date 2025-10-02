package com.bookstore.controller;

import com.bookstore.dto.BookDto;
import com.bookstore.dto.CategoryDto;
import com.bookstore.service.BookService;
import com.bookstore.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CategoryService categoryService;

    // Browse books with optional category filter
    @GetMapping
    public String listBooks(@RequestParam(value = "category", required = false) String category, Model model) {
        List<CategoryDto> categories = categoryService.getAllCategories();
        List<BookDto> books;

        if (category == null || category.equalsIgnoreCase("All")) {
            books = bookService.getAllBooks();
        } else {
            books = bookService.getBooksByCategory(category);
        }

        model.addAttribute("categories", categories);
        model.addAttribute("books", books);
        model.addAttribute("selectedCategory", category != null ? category : "All");
        return "book_list"; // this should be book_list.html
    }

    // Show form to add a new book
    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new BookDto());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "add-book"; // maps to add-book.html
    }

    // Handle form submit for adding book
    @PostMapping("/add")
    public String addBook(@ModelAttribute("book") BookDto bookDto) {
        bookService.saveBook(bookDto);
        return "redirect:/books";
    }

    // Show form to edit existing book
    @GetMapping("/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model) {
        BookDto bookDto = bookService.getBookById(id);
        model.addAttribute("book", bookDto);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "edit-book"; // maps to edit-book.html
    }

    // Handle update submission
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute("book") BookDto bookDto) {
        bookService.updateBook(id, bookDto);
        return "redirect:/books";
    }

    // Delete a book by ID
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    // View details of a single book (optional enhancement)
    @GetMapping("/view/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        BookDto bookDto = bookService.getBookById(id);
        model.addAttribute("book", bookDto);
        return "view-book"; // maps to view-book.html
    }
    
    @GetMapping("/books/{id}")
    public String viewBookDetails(@PathVariable Long id, Model model) {
        BookDto book = bookService.getBookById(id); // Assuming service returns BookDto
        model.addAttribute("book", book);
        return "book-details"; // Thymeleaf template name
    }
    
    

}
