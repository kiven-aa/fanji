package com.fanji.filter;

import com.fanji.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService; // Spring Security 提供的用户详情服务（后续实现）

    @Value("${jwt.header}")
    private String tokenHeader; // 请求头字段名（Authorization）

    @Value("${jwt.prefix}")
    private String tokenPrefix; // Token 前缀（Bearer）

    /**
     * 核心过滤逻辑（每个请求都会执行）
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            // 1. 提取请求头中的 Token（Authorization: Bearer xxxxxx）
            String token = extractTokenFromRequest(request);
            if (token != null) {
                // 3. 从 Token 中获取用户名
                String username = jwtUtil.extractUsername(token);

                // 2. 验证 Token 有效性
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                if (jwtUtil.validateToken(token,userDetails)) {
                    request.setAttribute("userName", username);
                    // 4. 创建认证对象，存入 SecurityContext（让 Spring Security 识别当前用户）
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null, // Token 认证无需密码凭证
                            userDetails.getAuthorities()
                    );
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        } catch (Exception e) {
            // Token 验证失败（如过期、签名错误），不存入认证对象，后续会返回 401/403
            logger.error("JWT Token 认证失败：", e);
        }

        // 5. 继续执行过滤器链（放行请求到下一个过滤器/Security 权限判断/业务接口）
        filterChain.doFilter(request, response);
    }

    /**
     * 辅助方法：从请求头提取 Token
     */
    private String extractTokenFromRequest(HttpServletRequest request) throws Exception {
        String authHeader = request.getHeader(tokenHeader);
        // 检查请求头是否包含 "Bearer " 前缀
        if (StringUtils.hasText(authHeader) && authHeader.startsWith(tokenPrefix)) {
            // 截取 "Bearer" 后的 Token 串（下标 6 开始，跳过 "Bearer"）
            return authHeader.substring(6);
        }
        // 提取token失败抛出异常
        throw new Exception();
    }
}
