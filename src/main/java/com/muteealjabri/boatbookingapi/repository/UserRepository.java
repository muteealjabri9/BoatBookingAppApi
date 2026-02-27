package com.muteealjabri.boatbookingapi.repository;

import com.muteealjabri.boatbookingapi.entity.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface  UserRepository extends JpaRepository<UserModel,Integer> {


    Optional<UserModel> findByEmail(String email);
}
