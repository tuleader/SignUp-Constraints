package com.example.signup;

public class SignUpRequest {
    public final String username;
    public final String email;
    public final String password;
    public final String confirmPassword;
    public final int age;

    public SignUpRequest(String username, String email, String password, String confirmPassword, int age) {
        this.username = username == null ? "" : username.trim();
        this.email = email == null ? "" : email.trim();
        this.password = password == null ? "" : password;
        this.confirmPassword = confirmPassword == null ? "" : confirmPassword;
        this.age = age;
    }
}
