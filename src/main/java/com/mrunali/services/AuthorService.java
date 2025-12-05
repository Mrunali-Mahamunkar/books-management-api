package com.mrunali.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mrunali.models.Author;
import com.mrunali.repositories.AuthorRepository;
import com.mrunali.responsewrapper.ResponseUtility;

@Service
public class AuthorService {

	@Autowired
	AuthorRepository authorRepository;
	
	public ResponseEntity<?> addAuthor(Author author)
	{
		Author savedAuthor=authorRepository.save(author);
		return ResponseUtility.universalResponse("Following Author added.", savedAuthor, HttpStatus.OK); 
	}
	
	public ResponseEntity<?> getAllAuthors()
	{
		List<Author> authors=authorRepository.findAll();
		return ResponseUtility.universalResponse("Following Authors found", authors, HttpStatus.FOUND); 
	}
	
	public ResponseEntity<?> getAuthorkByID(Long authorId)
	{
		Optional<Author> author=authorRepository.findById(authorId);
		{
			if(author.isPresent())
			{
				return ResponseUtility.universalResponse("Following Author found", author, HttpStatus.FOUND); 
			}
			else
			{
				return ResponseUtility.universalResponse("Author not found with id "+authorId, null, HttpStatus.NOT_FOUND); 
			}
		}
	}
	
	public ResponseEntity<?> updateAuthor(Long authorId, Author author) 
	{
        return authorRepository.findById(authorId).map(existing -> 
        {
        	existing.setAuthorName(author.getAuthorName());
            return ResponseUtility.universalResponse("Author updated", authorRepository.save(existing), HttpStatus.OK);
        })
            .orElse(ResponseUtility.universalResponse("Author not found", null, HttpStatus.NOT_FOUND));
    }

    public ResponseEntity<?> deleteAuthor(Long authorId) 
    {
        if (!authorRepository.existsById(authorId))
        {
            return ResponseUtility.universalResponse("Author not found", null, HttpStatus.NOT_FOUND);
        }
        else
        {
        	authorRepository.deleteById(authorId);
            return ResponseUtility.universalResponse("Author deleted", null, HttpStatus.OK);
        }       
    }
}
