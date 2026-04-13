package com.learn;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/auth/*")
public class AuthServlet extends HttpServlet {
    @Override
    public void init(){
        System.out.println("INIT");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException{
        
        String path = req.getPathInfo();

        if( path == null ){
            sendResponse( resp, 404, "Invalid URL" );
            return;
        }
        
        switch (path) {
            case "/login":
                loginHandler(req, resp);
                break;
            case "/register":
                registerHandler(req, resp);
                break;
            default:
                sendResponse(resp, 404, "Not Found");
        }

    }

    private void loginHandler(HttpServletRequest req, HttpServletResponse resp) throws IOException{
        sendResponse(resp, 200, "Login Successfull!");
    }

    private void registerHandler(HttpServletRequest req, HttpServletResponse resp) throws IOException{
        sendResponse(resp, 201, "Register Successfull!");
        return;
    }

    private void sendResponse(HttpServletResponse resp, int status, String message)
            throws IOException {

        resp.setContentType("application/json");
        resp.setStatus(status);

        String json = "{\"message\":\"" + message + "\"}";
        resp.getWriter().write(json);
    }
    
    @Override
    public void destroy(){
        System.out.println("DESTROY");
    }

}
