package com.mrunali.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mrunali.models.ISBN;

@Repository
public interface IsbnRepository extends JpaRepository<ISBN, Long> {

}
