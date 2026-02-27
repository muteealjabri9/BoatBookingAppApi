package com.muteealjabri.boatbookingapi.dao;

import com.muteealjabri.boatbookingapi.entity.UserModel;
import com.muteealjabri.boatbookingapi.requests.LoginRequestBody;

import java.util.Optional;

public interface UserDao {

    UserModel save(UserModel user);

    Optional<UserModel> findByEmailAndPassword(String email,String password);

    Optional<UserModel> findByEmail(String email);
}
