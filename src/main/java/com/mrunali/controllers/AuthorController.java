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
import org.springframework.web.bind.annotation.RestController;

import com.mrunali.models.Author;
import com.mrunali.services.AuthorService;

@RestController
@RequestMapping("/api/v2")
public class AuthorController {

	@Autowired
	AuthorService authorService;
	
	@PostMapping("/authors")
	public ResponseEntity<?> addAuthor(@RequestBody Author author)
	{
		return authorService.addAuthor(author);
	}
	
	@GetMapping("/get-all-authors")
	public ResponseEntity<?> getAllAuthors()
	{
		return authorService.getAllAuthors();
	}
	
	@GetMapping("/get-author/{authorId}")
	public ResponseEntity<?> getAuthorkByID(@PathVariable Long authorId)
	{
		return authorService.getAuthorkByID(authorId);
	}
	
	@PutMapping("/update-author/{authorId}")
	public ResponseEntity<?> updateAuthor(@PathVariable Long authorId, @RequestBody Author author) 
	{
		return authorService.updateAuthor(authorId, author);
	}
	
	@DeleteMapping("/delete-author/{authorId}")
	public ResponseEntity<?> deleteAuthor(@PathVariable Long authorId)
	{
		return authorService.deleteAuthor(authorId);
	}
}
