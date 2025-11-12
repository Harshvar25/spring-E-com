package com.sahara.SpringEcom.Repo;

import com.sahara.SpringEcom.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {

    User findByUsername(String username);
}
