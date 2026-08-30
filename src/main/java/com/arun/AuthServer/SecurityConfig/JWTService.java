package com.arun.AuthServer.SecurityConfig;

import io.jsonwebtoken.Jwts;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

@Service
public class JWTService {
    private final PrivateKey privateKey;
    public JWTService(){
        this.privateKey = loadPrivateKey();
    }
    private PrivateKey loadPrivateKey(){
        try{
            ClassPathResource resource = new ClassPathResource("/keys/private_key.pem");
            InputStream inputStream = resource.getInputStream();
            String key = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            key = key
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", "");
            byte[] decodedKey = Base64.getDecoder().decode(key);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decodedKey);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePrivate(keySpec);
        }
        catch (Exception e){
            throw new RuntimeException("Failed to RSA Private key"+e.getMessage());
        }
    }
    public String generateToken(String email,String role){
        long expirationTime = 60 * 60 * 1000;
        return Jwts
                .builder()
                .subject(email)
                .claim("role",role)
                .issuedAt(new Date())
                .expiration(new Date(
                        System.currentTimeMillis()+expirationTime
                ))
                .signWith(privateKey,Jwts.SIG.RS256)
                .compact();
    }
}
