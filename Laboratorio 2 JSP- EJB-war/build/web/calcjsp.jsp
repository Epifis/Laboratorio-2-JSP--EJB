<%-- 
    Document   : calcjsp
    Created on : 15/03/2026, 10:46:50 PM
    Author     : alexa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Calculadora Básica</title>
    </head>
    <body>
        <form action="calcservlet" method="POST">
            <input type="text" name="t1" value="<%= request.getAttribute("a") != null ? request.getAttribute("a") : "" %>" placeholder="a">
            <input type="text" name="t2" value="<%= request.getAttribute("b") != null ? request.getAttribute("b") : "" %>" placeholder="b">
            <select name="op">
                <option value="add" <%= "add".equals(request.getAttribute("op")) ? "selected" : "" %>>+</option>
                <option value="sub" <%= "sub".equals(request.getAttribute("op")) ? "selected" : "" %>>-</option>
                <option value="mul" <%= "mul".equals(request.getAttribute("op")) ? "selected" : "" %>>*</option>
                <option value="div" <%= "div".equals(request.getAttribute("op")) ? "selected" : "" %>>/</option>
                <option value="mod" <%= "mod".equals(request.getAttribute("op")) ? "selected" : "" %>>%</option>
                <option value="sqr" <%= "sqr".equals(request.getAttribute("op")) ? "selected" : "" %>>al cuadrado</option>
            </select>
            <input type="submit" value="=">
        </form>
    </body>
</html>