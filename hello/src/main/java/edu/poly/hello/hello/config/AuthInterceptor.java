package edu.poly.hello.hello.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    HttpSession session;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        Object user = session.getAttribute("user"); // Giả sử lưu user vào session

        if (user == null) {
            // Lưu trang họ đang định vào để sau khi login thì quay lại
            session.setAttribute("security-uri", uri);
            response.sendRedirect("/auth/login?message=Vui long dang nhap!");
            return false;
        }
        return true;
    }
}
