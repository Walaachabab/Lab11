package com.udemycourse.springboot.lab11.Repository;


import com.udemycourse.springboot.lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserByUserId(Integer userId);

    List<User> findUsersByRegistrationDateAfter(LocalDate date);

}
