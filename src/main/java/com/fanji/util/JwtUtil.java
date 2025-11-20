package com.fanji.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT 工具类：生成 Token、验证 Token、解析 Token 中的信息
 */
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret; // 密钥

    @Value("${jwt.expiration}")
    private long expiration; // 过期时间（毫秒）

    /**
     * 辅助方法：从请求头提取 Token 再从token获取用户名
     */
    public String getUsername(String requestToken) {
        return extractUsername(requestToken.substring(6));
    }

    /**
     * 从 Token 中获取用户名（或用户唯一标识）
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * 从 Token 中获取过期时间
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * 提取 Token 中的自定义声明（如用户 ID、角色等）
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * 解析 Token 中的所有声明
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
    }

    /**
     * 验证 Token 是否过期
     */
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * 生成 Token（基于用户信息，如用户名/用户ID）
     */
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        // 可添加自定义声明（如用户 ID、角色等），示例：
        // claims.put("userId", user.getId());
        // claims.put("role", user.getRole());
        return createToken(claims, userDetails.getUsername());
    }

    /**
     * 构建 Token（指定声明和主题）
     */
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims) // 自定义声明
                .setSubject(subject) // 主题（通常是用户名/用户ID）
                .setIssuedAt(new Date(System.currentTimeMillis())) // 签发时间
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // 过期时间
                .signWith(SignatureAlgorithm.HS256, secret) // 签名算法（HS256，需密钥）
                .compact();
    }

    /**
     * 验证 Token 有效性（用户名匹配 + 未过期）
     */
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public static void main(String[] args) {
        String secret = "14254678567fhggjjj";
        String testToken = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ6amYiLCJleHAiOjE3NjM1NTM1ODMsImlhdCI6MTc2MzU0OTk4M30.arq2SuyadScEyr97HRFkoX743C6zo1Cl9ZV9KqTjp4g";
        try {
            Claims body = Jwts.parser().setSigningKey(secret).parseClaimsJws(testToken).getBody();
            System.out.println(body.getSubject());
        }catch (Exception e){
            e.printStackTrace();
        }


    }
}