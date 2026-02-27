package com.muteealjabri.boatbookingapi.services;

import com.muteealjabri.boatbookingapi.entity.UserModel;
import org.springframework.stereotype.Service;

public interface UserServices {
    UserModel register(UserModel user);

    UserModel login(String email, String password);
}
