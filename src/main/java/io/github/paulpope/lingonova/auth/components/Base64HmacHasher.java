package io.github.paulpope.lingonova.auth.components;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class Base64HmacHasher implements CodeHasher {
    private final static String HMAC_ALGORITHM = "HmacSHA256";
    private final Mac mac;

    public Base64HmacHasher(String secret) {
        try {
            mac = Mac.getInstance(HMAC_ALGORITHM);
            SecretKeySpec key = new SecretKeySpec(secret.getBytes(), HMAC_ALGORITHM);
            mac.init(key);
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("Hex hmac algorithm not found");
        }
    }

    @Override
    public boolean matches(String raw, String hash) {
        byte[] decodedHashBytes = Base64.getDecoder().decode(hash);
        byte[] newHashBytes = mac.doFinal(raw.getBytes());

        return MessageDigest.isEqual(decodedHashBytes, newHashBytes);
    }

    @Override
    public String encode(String raw) {
        byte[] byteHash = mac.doFinal(raw.getBytes());

        return Base64.getEncoder().encodeToString(byteHash);
    }
}
