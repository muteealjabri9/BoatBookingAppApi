package com.muteealjabri.boatbookingapi.dao;

import com.muteealjabri.boatbookingapi.entity.UserModel;
import com.muteealjabri.boatbookingapi.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserDaoImpl implements UserDao{
    private final UserRepository userRepository;

    public UserDaoImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserModel save(UserModel user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<UserModel> findByEmailAndPassword(String email, String password) {
        return null;
    }

    @Override
    public Optional<UserModel> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
