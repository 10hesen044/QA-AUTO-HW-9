package com.qatraning;

import java.util.stream.Stream;

public class LoginService {
    public String Login(String username, String password){
        if (username == null || username.isEmpty() || !username.equals("admin")){
            //throw new IllegalArgumentException("Username is incorrect");
            return "Username is incorrect";
        }
        if (password == null || password.isEmpty() || !password.equals("admin123")){
            //throw new IllegalArgumentException("Password is incorrect");
            return "Password is incorrect";
        }
        if (username.equals("admin") && password.equals("admin123")){
            return "Login was successfull";
        }
        return "Username or password is incorrect";
    }
    public static boolean isValidEmail(String email){
        return email != null && email.matches("[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }


}
