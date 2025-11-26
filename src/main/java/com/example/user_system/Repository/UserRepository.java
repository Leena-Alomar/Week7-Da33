package com.example.user_system.Repository;

import com.example.user_system.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    User findUserById(Integer id);
    User findUserByEmailI(String Email);
    @Query(" select e from User e where e.age>=?1")
    List<User> findUserByAge(Integer age);
    @Query("select s from User s where s.role=?1")
    List<User> findUserByRole(String role);
    User findUserByPasswordUsername(String username, String password);

}
