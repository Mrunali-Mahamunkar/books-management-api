package com.mrunali.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mrunali.models.Edition;
import com.mrunali.services.EditionService;

@RestController
@RequestMapping("/api/v2")
public class EditionController {

	@Autowired
	EditionService editionService;
	
	@PostMapping("/editions/{bookId}")
	public ResponseEntity<?> assignEdition(@RequestBody Edition edition,@PathVariable Long bookId)
	{
		return editionService.assignEdition(edition, bookId);
	}
	
	@GetMapping("/get-editions")
	public ResponseEntity<?> getAllEdition()
	{
		return editionService.getAllEdition();
	}
	
	@DeleteMapping("/delete-editions/{editionId}")
	public ResponseEntity<?> deleteEdition(@PathVariable Long editionId) 
	{
		return editionService.deleteEdition(editionId);
	}
}
