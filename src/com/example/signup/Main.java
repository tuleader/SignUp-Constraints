package com.example.signup;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SignUpService service = new SignUpService();
        Scanner sc = new Scanner(System.in);

        System.out.print("username: ");
        String u = sc.nextLine();

        System.out.print("email: ");
        String e = sc.nextLine();

        System.out.print("password: ");
        String p = sc.nextLine();

        System.out.print("confirm: ");
        String c = sc.nextLine();

        System.out.print("age: ");
        int age = Integer.parseInt(sc.nextLine());

        ValidationResult result = service.register(new SignUpRequest(u, e, p, c, age));
        if (result.isSuccess()) {
            System.out.println("Đăng ký thành công (v1)!");
        } else {
            System.out.println("Đăng ký thất bại (v1): " + result);
        }
    }
}
