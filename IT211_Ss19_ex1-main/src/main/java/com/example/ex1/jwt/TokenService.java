package com.example.ex1.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class TokenService {

    // Khóa bí mật phải đủ dài cho HS256
    private final String SECRET_KEY = "superSecretKey_superSecretKey_superSecretKey_123456";

    // Chuyển chuỗi secret thành key
    private final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // Access Token có thời hạn 15 phút
    private final long ACCESS_TOKEN_EXPIRATION_MS =
            TimeUnit.MINUTES.toMillis(15);

    // Tạo Access Token
    public String generateAccessToken(String username) {
        Date now = new Date();

        // Thời gian hết hạn = hiện tại + 15 phút
        Date expiryDate =
                new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(key)
                .compact();
    }

    // Kiểm tra token còn hợp lệ hay không
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Lấy thông tin chứa trong token
    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public static void main(String[] args) {
        TokenService tokenService = new TokenService();

        String token =
                tokenService.generateAccessToken("tuan");

        Claims claims =
                tokenService.getClaims(token);

        Date issuedAt = claims.getIssuedAt();
        Date expiration = claims.getExpiration();

        long durationMs =
                expiration.getTime() - issuedAt.getTime();

        long durationMinutes =
                TimeUnit.MILLISECONDS.toMinutes(durationMs);

        System.out.println("Access Token:");
        System.out.println(token);

        System.out.println("Thoi gian tao token: " + issuedAt);
        System.out.println("Thoi gian het han token: " + expiration);
        System.out.println("Thoi gian song cua token: "
                + durationMinutes + " phut");

        boolean isValid =
                tokenService.validateToken(token);

        System.out.println("Token hien tai co hop le khong? "
                + isValid);
    }
}