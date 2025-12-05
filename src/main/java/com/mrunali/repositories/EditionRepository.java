package com.mrunali.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mrunali.models.Edition;

@Repository
public interface EditionRepository extends JpaRepository<Edition, Long>{

}
