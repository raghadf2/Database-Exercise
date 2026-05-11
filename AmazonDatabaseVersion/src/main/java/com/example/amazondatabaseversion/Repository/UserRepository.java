package com.example.amazondatabaseversion.Repository;

import com.example.amazondatabaseversion.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
}
