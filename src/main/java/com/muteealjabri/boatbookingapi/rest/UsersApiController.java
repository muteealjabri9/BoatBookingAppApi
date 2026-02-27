package com.muteealjabri.boatbookingapi.rest;

import com.muteealjabri.boatbookingapi.entity.UserModel;
import com.muteealjabri.boatbookingapi.requests.LoginRequestBody;
import com.muteealjabri.boatbookingapi.response.BaseResponse;
import com.muteealjabri.boatbookingapi.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/api/users")
public class UsersApiController {

    private UserServices userServices;

     @Autowired
    public UsersApiController(UserServices userServices) {
        this.userServices = userServices;
    }

    @PostMapping("/register")
    public BaseResponse<UserModel> register(@RequestBody UserModel user) {
        System
                .out
                .println(
                        "Register"
                );
        UserModel savedUser = userServices.register(user);

        return new BaseResponse<>(

                "User registered successfully",

                true,

                savedUser
        );
    }

    @GetMapping("/login")
    public BaseResponse<UserModel> login(@RequestBody LoginRequestBody loginRequestBody){
        UserModel loginedUser = userServices.login(loginRequestBody.getEmail()
        ,loginRequestBody
                        .getPassword());

        return new BaseResponse<>(

                "User Login successfully",

                true,

                loginedUser
        );


    }

    @GetMapping("/test")
    public String test(@RequestBody LoginRequestBody loginRequestBody){


        return "Test";


    }

}
