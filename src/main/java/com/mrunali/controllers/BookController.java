package com.mrunali.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mrunali.models.Book;
import com.mrunali.services.BookService;

@RestController
@RequestMapping("/api/v2")
public class BookController {
	
	@Autowired
	BookService bookService;

	@PostMapping("/books")
	public ResponseEntity<?> addBook(@RequestBody Book book)
	{
		return bookService.addBook(book);
	}
	
	@GetMapping("/get-all-books")
	public ResponseEntity<?> getAllBooks()
	{
		return bookService.getAllBooks();
	}
	
	@GetMapping("get-book/{bookId}")
	public ResponseEntity<?> getBookByID(@PathVariable Long bookId)
	{
		return bookService.getBookByID(bookId);
	}
	
	@PutMapping("/update-book/{bookId}")
	 public ResponseEntity<?> updateBook(@PathVariable Long bookId,@RequestBody Book book) 
	 {
		 return bookService.updateBook(bookId, book);
	 }
	 
	@DeleteMapping("/delete-book/{bookId}")
	 public ResponseEntity<?> deleteBook(@PathVariable Long bookId)
	 {
		 return bookService.deleteBook(bookId);
	 }
	 
	@PostMapping("/books/{bookId}/authors/{authorId}")
	public ResponseEntity<?> addBooktoAuthor(@PathVariable long bookId,@PathVariable long authorId)
	{
		return bookService.addBooktoAuthor(bookId, authorId);
	}
	
	@GetMapping("/books/search")
	public ResponseEntity<?> searchBooks(
	        @RequestParam(required = false) String name,
	        @RequestParam(required = false) String authorName,
	        @RequestParam(required = false, defaultValue = "asc") String direction
	) {
	    return bookService.searchBooks(name, authorName, direction);
	}
}
