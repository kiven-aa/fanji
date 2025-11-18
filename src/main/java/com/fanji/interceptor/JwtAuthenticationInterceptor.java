package com.fanji.interceptor;

import com.fanji.util.JwtUtil;
import com.fanji.util.Result; // 后续会创建通用返回类
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * JWT 认证拦截器：验证请求头中的 Token
 */
@Component
public class JwtAuthenticationInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService; // Spring Security 提供的用户详情服务（后续实现）

    @Value("${jwt.header}")
    private String tokenHeader; // 请求头字段名（Authorization）

    @Value("${jwt.prefix}")
    private String tokenPrefix; // Token 前缀（Bearer）

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 放行 OPTIONS 预检请求（跨域必备）
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true; // 直接放行，不验证 Token
        }

        // 1. 从请求头中获取 Token
        String authHeader = request.getHeader(tokenHeader);
        if (authHeader == null || !authHeader.startsWith(tokenPrefix)) {
            // 无 Token 或格式错误，返回 401 未授权
            response401(response, "请先登录获取 Token");
            return false;
        }

        // 2. 提取 Token（去掉前缀 "Bearer "）
        String token = authHeader.substring(tokenPrefix.length()).trim();

        // 3. 从 Token 中获取用户名
        String username = jwtUtil.extractUsername(token);
        if (username == null) {
            response401(response, "Token 无效（无法解析用户名）");
            return false;
        }

        // 4. 验证 Token 有效性
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        if (!jwtUtil.validateToken(token, userDetails)) {
            response401(response, "Token 已过期或无效");
            return false;
        }

        // 5. Token 有效，放行（可将用户信息存入 Request 供后续接口使用）
        request.setAttribute("username", username);
        return true;
    }

    /**
     * 统一返回 401 未授权响应
     */
    private void response401(HttpServletResponse response, String msg) throws Exception {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401 状态码
        Result result = Result.loginError(msg);
        response.getWriter().write(new ObjectMapper().writeValueAsString(result));
    }
}