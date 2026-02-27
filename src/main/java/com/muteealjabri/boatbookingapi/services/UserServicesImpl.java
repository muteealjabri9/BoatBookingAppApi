package com.muteealjabri.boatbookingapi.services;

import com.muteealjabri.boatbookingapi.dao.UserDao;
import com.muteealjabri.boatbookingapi.entity.UserModel;
import com.muteealjabri.boatbookingapi.exceptions.EmailAlreadyRegistered;
import com.muteealjabri.boatbookingapi.exceptions.UserNotFoundException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServicesImpl implements UserServices{

    private final UserDao userDAO;

    private final PasswordEncoder encoder;

    public UserServicesImpl(UserDao userDAO,
                            @Qualifier("passwordEncoder") PasswordEncoder encoder) {
        this.userDAO = userDAO;
        this.encoder = encoder;
    }

    @Override
    public UserModel register(UserModel user) {
        if (userDAO.findByEmail(user.getEmail()).isPresent()) {

            throw new EmailAlreadyRegistered("Email already exists");
        }
        user.setPassword(encoder.encode(user.getPassword()));



        return userDAO.save(user);
    }

    @Override
    public UserModel login(String email, String password) {
        Optional<UserModel> user = Optional.ofNullable(userDAO.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found")));
        if(user.isPresent()){
            if (!encoder.matches(password, user.get().getPassword())) {

                throw new UserNotFoundException("Invalid password");
            }
        }



        return user.get();
    }
}
