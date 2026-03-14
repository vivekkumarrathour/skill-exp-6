package klu.skill6;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;  // annotations you already used

@RestController
public class LibraryController {

    // In-memory list to store books
    List<Book> bookList = new ArrayList<Book>();

    // 2️⃣ Welcome message
    // http://localhost:8080/welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 3️⃣ return total books count
    // http://localhost:8080/count
    @GetMapping("/count")
    public int getCount() {
        return 500;   // sample number
    }

    // 4️⃣ return sample price
    // http://localhost:8080/price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 5️⃣ return list of book titles
    // http://localhost:8080/books
    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> titles = new ArrayList<String>();
        titles.add("Java Programming");
        titles.add("Spring Boot Basics");
        titles.add("Web Development Guide");

        return titles;
    }

    // 6️⃣ get book details using PathVariable
    // http://localhost:8080/books/1
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable("id") int id) {
        return "Details of Book ID: " + id;
    }

    // 7️⃣ search book using request parameter
    // http://localhost:8080/search?title=Java
    @GetMapping("/search")
    public String searchBook(@RequestParam("title") String title) {
        return "Searching for book: " + title;
    }

    // 8️⃣ author name using path variable
    // http://localhost:8080/author/James
    @GetMapping("/author/{name}")
    public String author(@PathVariable("name") String name) {
        return "Books written by Author: " + name;
    }

    // 9️⃣ add book using POST
    // POST → http://localhost:8080/addbook
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully";
    }

    // 🔟 view all added books
    // http://localhost:8080/viewbooks
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
