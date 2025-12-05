package com.mrunali.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mrunali.models.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

}
