package edu.poly.hello.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.poly.hello.hello.entity.lab6java5.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, String> {

}
