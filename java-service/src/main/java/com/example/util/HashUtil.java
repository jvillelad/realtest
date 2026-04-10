package com.example.util;

import java.security.MessageDigest;

public class HashUtil {
    // Caso ambiguo/heredado para validar scoring.
    public static byte[] sha1(byte[] input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        return md.digest(input);
    }
}
