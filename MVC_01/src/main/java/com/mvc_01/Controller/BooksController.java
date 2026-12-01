
package com.mvc_01.Controller;

import com.mvc_01.Entity.BookEntity;
import com.mvc_01.Repo.BookRepo;
import com.mvc_01.dto.BooksDto;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/books-store")
public class BooksController {

    private final BookRepo bookRepo;

    private static final Set<String> ALLOWED_IMAGE_TYPES =
            Set.of("image/jpeg", "image/png", "image/webp");

    public BooksController(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    // Redirect to add book page
    @GetMapping("/")
    public String home() {
        return "redirect:/books-store/add";
    }

    // Display all books
    @GetMapping("/book")
    public String getBooks(Model model) {

        List<BookEntity> books = bookRepo.findAll();

        model.addAttribute("books", books);

        return "books";
    }

    // Display book registration form
    @GetMapping("/add")
    public String addBookForm(Model model) {

        model.addAttribute("booksDto", new BooksDto());

        return "add-book";
    }

    // Save book details and image
    @PostMapping("/bookdata")
    public String saveBooks(@ModelAttribute("booksDto") BooksDto booksDto) throws IOException {

        BookEntity book = new BookEntity();

        book.setBookName(booksDto.getBookName());
        book.setAuthorName(booksDto.getAuthorName());
        book.setBookPrice(booksDto.getBookPrice());
        book.setBookDescription(booksDto.getBookDescription());

        MultipartFile image = booksDto.getBookImg();

        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Book image is required");
        }

        String contentType = image.getContentType();

        if (contentType == null ||
                !ALLOWED_IMAGE_TYPES.contains(contentType)) {
            throw new IllegalArgumentException("Only JPG, PNG and WEBP images are allowed");
        }

        if (image.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("Image size must not exceed 5 MB");
        }

        book.setBookImg(image.getBytes());
        book.setBookImgContentType(contentType);

        bookRepo.save(book);

        return "redirect:/books-store/book";
    }

    // Display book image
    @GetMapping("/image/{id}")
    @ResponseBody
    public ResponseEntity<byte[]> getBookImage(
            @PathVariable Integer id) {

        return bookRepo.findById(id)
                .filter(book -> book.getBookImg() != null)
                .map(book -> ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(
                                book.getBookImgContentType()))
                        .body(book.getBookImg()))
                .orElse(ResponseEntity.notFound().build());
    }
}
