package com.mrunali.services;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mrunali.models.Author;
import com.mrunali.models.Book;
import com.mrunali.models.ISBN;
import com.mrunali.repositories.AuthorRepository;
import com.mrunali.repositories.BookRepository;
import com.mrunali.repositories.IsbnRepository;
import com.mrunali.responsewrapper.ResponseUtility;
import com.mrunali.specification.BookSpecification;

@Service
public class BookService {

	@Autowired
	BookRepository bookRepository;
	
	@Autowired
	AuthorRepository authorRepository;
	
	@Autowired
	IsbnRepository isbnRepository;
	
	public ResponseEntity<?> addBook(Book book)
	{
		ISBN isbn=book.getIsbn();
		ISBN savedIsbn=isbnRepository.save(isbn);
	    book.setIsbn(savedIsbn);
		Book savedBook=bookRepository.save(book);
		return ResponseUtility.universalResponse("Following Book added", savedBook, HttpStatus.OK); 
	}
	
	public ResponseEntity<?> getAllBooks()
	{
		List<Book> books=bookRepository.findAll();
		return ResponseUtility.universalResponse("Following Books found", books, HttpStatus.FOUND); 
	}
	
	public ResponseEntity<?> getBookByID(Long bookId)
	{
		Optional<Book> book=bookRepository.findById(bookId);
		{
			if(book.isPresent())
			{
				return ResponseUtility.universalResponse("Following Book found", book, HttpStatus.FOUND); 
			}
			else
			{
				return ResponseUtility.universalResponse("Book not found with id "+bookId, null, HttpStatus.NOT_FOUND); 
			}
		}
	}
	
	 public ResponseEntity<?> updateBook(Long bookId, Book book) 
	 {
	        return bookRepository.findById(bookId).map(existingBook -> {

	                    existingBook.setBookName(book.getBookName());
	                    existingBook.setPrice(book.getPrice());
	                    existingBook.setPublishDate(book.getPublishDate());

	                    if (book.getIsbn() != null) 
	                    {
	                        ISBN savedIsbn = isbnRepository.save(book.getIsbn());
	                        existingBook.setIsbn(savedIsbn);
	                    }

	                    Book saved = bookRepository.save(existingBook);
	                    return ResponseUtility.universalResponse("Book updated", saved, HttpStatus.OK);
	                })
	                .orElse(ResponseUtility.universalResponse("Book not found", null, HttpStatus.NOT_FOUND));
	    }
	
    public ResponseEntity<?> deleteBook(Long bookId) 
    {
    	
        if (!bookRepository.existsById(bookId)) 
        {
            return ResponseUtility.universalResponse("Book not found", null, HttpStatus.NOT_FOUND);
        }
        else 
        {
        	bookRepository.deleteById(bookId);
            return ResponseUtility.universalResponse("Book deleted", null, HttpStatus.OK);
        }      
    }
	
	public ResponseEntity<?> addBooktoAuthor(long bookId, long authorId)
	{
		boolean isBookExist=bookRepository.existsById(bookId);
		boolean isAuthorExist=authorRepository.existsById(authorId);
		if(isBookExist && isAuthorExist)
		{
			Book book=bookRepository.findById(bookId).get();
			Author author=authorRepository.findById(authorId).get();
			
			book.getAuthors().add(author);
			author.getBook().add(book);
			
			bookRepository.save(book);
			authorRepository.save(author);
			return ResponseUtility.universalResponse("Author assigned to book", author.getAuthorName()+" is the Author of "+book.getBookName(), HttpStatus.OK); 
		}
		else
		{
			return ResponseUtility.universalResponse("Book with id "+bookId+" and Author with id "+authorId+" does not exist", null, HttpStatus.NOT_FOUND); 
		}
	}
	
	public ResponseEntity<?> searchBooks(String name, String authorName, String direction) {

	    Specification<Book> spec = Specification
	            .where(BookSpecification.hasBookName(name))
	            .and(BookSpecification.hasAuthorName(authorName));

	    Sort sort = Sort.by("price");

	    if (direction != null && direction.equalsIgnoreCase("desc")) {
	        sort = sort.descending();
	    } else {
	        sort = sort.ascending();
	    }

	    List<Book> result = bookRepository.findAll(spec, sort);

	    return ResponseUtility.universalResponse("Filtered books", result, HttpStatus.OK);
	}
}
