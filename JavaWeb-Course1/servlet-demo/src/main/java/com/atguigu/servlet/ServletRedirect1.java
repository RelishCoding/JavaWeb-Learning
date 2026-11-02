package com.atguigu.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servletRedirect1")
public class ServletRedirect1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 接收用户请求
        System.out.println("ServletRedirect1 执行了");

        System.out.println("ServletRedirect1 获取到参数 money = " + req.getParameter("money"));

        // 响应重定向
        // resp.setStatus(302);
        // resp.setHeader("location", "servletRedirect2");
        // 设置响应状态码为302，同时设置location响应头
        // resp.sendRedirect("servletRedirect2");
        // resp.sendRedirect("index.html");
        // resp.sendRedirect("WEB-INF/ServletForwardAndRedirectTest.html");
        resp.sendRedirect("http://www.baidu.com");
    }
}
