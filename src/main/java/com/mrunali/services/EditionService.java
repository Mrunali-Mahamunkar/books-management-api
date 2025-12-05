package com.mrunali.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.mrunali.models.Edition;
import com.mrunali.repositories.BookRepository;
import com.mrunali.repositories.EditionRepository;
import com.mrunali.responsewrapper.ResponseUtility;

@Service
public class EditionService {

	@Autowired
	EditionRepository editionRepository;
	
	@Autowired
	BookRepository bookRepository;
	
	public ResponseEntity<?> assignEdition(Edition editions, Long bookId)
	{
		boolean isBookExist=bookRepository.existsById(bookId);
		if(isBookExist)
		{
			editions.setBook(bookRepository.findById(bookId).get());
			Edition savedEdition=editionRepository.save(editions);
			return ResponseUtility.universalResponse("Edition is assigned to book with id "+bookId, savedEdition, HttpStatus.OK); 
		}
		else
		{
			return ResponseUtility.universalResponse("Book with id "+bookId+" does not exist.", null, HttpStatus.NOT_FOUND); 
		}
	}
	
	public ResponseEntity<?> getAllEdition()
	{
		List<Edition> editions=editionRepository.findAll();
		return ResponseUtility.universalResponse("Following Books editions found", editions, HttpStatus.FOUND); 
	}
	
	public ResponseEntity<?> deleteEdition(Long editionId) 
	{
        if (!editionRepository.existsById(editionId))
        {
        	return ResponseUtility.universalResponse("Edition not found", null, HttpStatus.NOT_FOUND);
        }
        else
        {
        	 editionRepository.deleteById(editionId);
             return ResponseUtility.universalResponse("Edition deleted", null, HttpStatus.OK);
        } 
    }
}
