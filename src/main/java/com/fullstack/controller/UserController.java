package com.fullstack.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import com.fullstack.entity.User;
import com.fullstack.service.IUserService;
import com.fullstack.service.UserServiceImpl;

public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            String userName = request.getParameter("userName");
            String userContactNoStr = request.getParameter("userContactNo");
            long userContactNo = Long.parseLong(userContactNoStr);
            String userAddress = request.getParameter("userAddress");
            String userEmailId = request.getParameter("userEmailId");
            String userPassword = request.getParameter("userPassword");

            User user = new User(userName, userContactNo, userAddress, userEmailId, userPassword);

            IUserService userService = new UserServiceImpl();
            userService.userSignUp(user);

            out.println("<h2>User SignUp Done Successfully</h2>");

        } catch (NumberFormatException e) {
            out.println("<h3>Invalid Contact Number!</h3>");
        } catch (Exception e) {
            out.println("<h3>Error during signup: " + e.getMessage() + "</h3>");
        } finally {
            out.flush();
            out.close();
        }
    }
}
