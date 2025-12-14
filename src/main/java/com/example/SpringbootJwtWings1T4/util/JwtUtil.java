package com.example.SpringbootJwtWings1T4.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;
import java.util.Date;

@Component
public class JwtUtil {

    private final static String SECRET_KEY = "ThisIsASecretKeyThisIsASecretKeyThisIsASecretKey";

    private final static long EXPIRATION_TIME = 24*60*60*1001;//in millisecond

    public String generateToken(UserDetails userDetails) {

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }


    public Claims extractallClaims(String token){

        return Jwts.parser().setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token){

        Claims claims = extractallClaims(token);
        return claims.getSubject();
     }

     public Date extractExpiry(String token){
        Claims claims = extractallClaims(token);
        return claims.getExpiration();

     }


     public boolean validateToekn(String token, UserDetails user){

        String username = extractUsername(token);
        Date expiry = extractExpiry(token);

        return (username.equals(user.getUsername()) && expiry.after(new Date(System.currentTimeMillis())));

     }

   /* public static void main(String[] args) {
        UserDetails user = User.withUsername("yashg6142@gmail.com")
                .password("1234")
                .authorities(new SimpleGrantedAuthority("ADMIN"))
                .build();

        JwtUtil jwtUtil = new JwtUtil();
        String token = jwtUtil.generateToken(user);
        String username = jwtUtil.extractUsername(token);
        Date expirationDate = jwtUtil.extractExpiry(token);

        boolean valid = jwtUtil.validateToekn(token, user);

        System.out.println(username);
        System.out.println(expirationDate);
        System.out.println(token);
        System.out.println(valid);
    }*/
}
