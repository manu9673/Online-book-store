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
@RequestMapping("/books") // All URLs will start with /books
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CategoryService categoryService;

    // ------------------------
    // LIST BOOKS
    // ------------------------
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
        return "book_list"; // book_list.html template
    }

    // ------------------------
    // SHOW ADD BOOK FORM
    // ------------------------
    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new BookDto());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "add-book"; // add-book.html template
    }

    // ------------------------
    // HANDLE ADD BOOK FORM SUBMIT
    // ------------------------
    @PostMapping("/add")
    public String addBook(@ModelAttribute("book") BookDto bookDto) {
        bookService.saveBook(bookDto);
        return "redirect:/books";
    }

    // ------------------------
    // SHOW EDIT BOOK FORM
    // ------------------------
    @GetMapping("/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model) {
        BookDto bookDto = bookService.getBookById(id);
        model.addAttribute("book", bookDto);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "edit-book"; // edit-book.html template
    }

    // ------------------------
    // HANDLE EDIT BOOK SUBMIT
    // ------------------------
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute("book") BookDto bookDto) {
        bookService.updateBook(id, bookDto);
        return "redirect:/books";
    }

    // ------------------------
    // DELETE BOOK
    // ------------------------
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    // ------------------------
    // VIEW SINGLE BOOK DETAILS
    // ------------------------
    @GetMapping("/view/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        BookDto bookDto = bookService.getBookById(id);
        model.addAttribute("book", bookDto);
        return "view-book"; // view-book.html template
    }

}