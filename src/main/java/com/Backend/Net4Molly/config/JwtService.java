package com.Backend.Net4Molly.config;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Service;
//
//import java.security.Key;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.function.Function;
//
//@Service
//public class JwtService {
//    private static final  String secretkey="7A25432A462D4A614E645267556B58703273357638782F413F4428472B4B6250" ;
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject); //the subject here here is the username for exapmle we have here the email
//    }
//    private Claims extractAllClaims(String token) {
//        return Jwts.parserBuilder().
//                setSigningKey(getSigningKey()).
//                build().
//                parseClaimsJws(token).
//                getBody();
//    }
//    public <T> T extractClaim(String token , Function<Claims,T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//    private Key getSigningKey() {
//        byte[] keyBytes = Decoders.BASE64.decode(secretkey);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//    public String generateToken(UserDetails userDetails) {
//        return generateToken(new HashMap<>(),userDetails);
//    }
//
//    public String generateToken(
//            Map<String,Object> extraclaims,
//            UserDetails userDetails
//    )
//    {
//        return Jwts.builder()
//                .setClaims(extraclaims
//                ).setSubject(userDetails.getUsername()).
//                setIssuedAt(new Date(System.currentTimeMillis())).
//                setExpiration(new Date(System.currentTimeMillis()+10000*60*24)).
//                signWith(getSigningKey(), SignatureAlgorithm.HS256)
//                .claim("state", isValid ? "valid" : "revoked").
//                compact();
//    }
//
//    public boolean isTokenValid(String token,UserDetails userDetails) {
//        final String username = extractUsername(token);
//        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
//    }
//
//
//    private boolean isTokenExpired(String token) {
//        return extractExpiration(token).before(new Date());
//    }
//
//    private Date extractExpiration(String token) {
//        return extractClaim(token,Claims::getExpiration);
//    }
//
//}

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
@Service
public class JwtService {
    private static final  String secretkey="7A25432A462D4A614E645267556B58703273357638782F413F4428472B4B6250" ;
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public <T> T extractClaim(String token , Function<Claims,T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretkey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails, true);
    }
    public String generateToken(Map<String,Object> extraclaims, UserDetails userDetails, boolean isValid) {
        long expirationTime = System.currentTimeMillis() + (1000 * 60 * 60 * 24); // 1 day
        return Jwts.builder()
                .setClaims(extraclaims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(expirationTime))
                .claim("state", isValid ? "valid" : "revoked") // add the state field to the token payload
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final Claims claims = extractAllClaims(token);
        final Date expiration = claims.getExpiration();
        final String state = (String) claims.get("state"); // get the state field from the token payload
        return userDetails.getUsername().equals(extractUsername(token))
                && expiration.after(new Date(System.currentTimeMillis()+10000*60*24))
                && "valid".equals(state); // check the state field along with the token expiration time
    }



}

