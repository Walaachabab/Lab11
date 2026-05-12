package com.udemycourse.springboot.lab11.Repository;


import com.udemycourse.springboot.lab11.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    Category findCategoryByCategoryId(Integer categoryId);

}
