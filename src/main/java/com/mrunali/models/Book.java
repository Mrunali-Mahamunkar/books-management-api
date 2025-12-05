package com.mrunali.models;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Data;

@Entity
@Data
public class Book {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	
	@NotNull(message="Please enter a book name")
	private String bookName;
	
	@DecimalMin("100.0")  
	@DecimalMax("500.0")
	private Double price;
	
	@Past
	private LocalDate publishDate;
	
	@OneToOne
	@JoinColumn(name="isbn_id")
	private ISBN isbn;
	
	@OneToMany(mappedBy="book")
	private List<Edition> editions;
	
	@ManyToMany
	@JsonIgnore
	@JoinTable(name = "book_author", joinColumns = @JoinColumn(name="book_id"),
	 inverseJoinColumns = @JoinColumn(name="author_id"))
	private List<Author> authors;
	
}
