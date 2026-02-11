package com.napa.marriage.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.napa.marriage.entities.Person;

public interface PersonRepository extends JpaRepository<Person, Long>{

}
