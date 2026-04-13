package com.learn;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EntryPoint extends HttpServlet {

    protected void doGet( HttpServletRequest req, HttpServletResponse resp ) throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setStatus(200);
        
        String json = "{ \"message\" : \"Hi Guys This is the backend server!!!!\" }";

        resp.getWriter().print(json);
        
    }

}
