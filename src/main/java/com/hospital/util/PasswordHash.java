package com.hospital.util;
import org.mindrot.jbcrypt.BCrypt;

public class PasswordHash {
    public static void main(String[] args) {
        String password = "Doctor@123";

        String hash = BCrypt.hashpw(
            password,
            BCrypt.gensalt(12)
        );

        System.out.println(hash);
    }
}