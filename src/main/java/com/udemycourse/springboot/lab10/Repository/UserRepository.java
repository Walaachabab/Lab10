package com.udemycourse.springboot.lab10.Repository;

import com.udemycourse.springboot.lab10.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer Id);
    User findUserByEmail(String email);


}
