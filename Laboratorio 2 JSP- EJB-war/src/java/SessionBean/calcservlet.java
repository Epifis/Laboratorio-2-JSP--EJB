/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SessionBean;

import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author alexa
 */
public class calcservlet extends HttpServlet {

    @EJB
    private calcbeanLocal calcbean;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // Obtener parámetros del formulario
        String t1 = request.getParameter("t1");
        String t2 = request.getParameter("t2");
        String op = request.getParameter("op");

        // Variables para los números y el resultado
        Integer a = null, b = null, resultado = null;
        String error = null;

        try {
            // Validar que al menos el primer número esté presente (para todas las operaciones)
            if (t1 == null || t1.trim().isEmpty()) {
                error = "El campo 'a' es obligatorio.";
            } else {
                a = Integer.parseInt(t1.trim());

                // Para las operaciones que necesitan dos números, validar el segundo
                if (!"sqr".equals(op)) {
                    if (t2 == null || t2.trim().isEmpty()) {
                        error = "El campo 'b' es obligatorio para esta operación.";
                    } else {
                        b = Integer.parseInt(t2.trim());
                    }
                }

                // Realizar la operación si no hay error
                if (error == null) {
                    switch (op) {
                        case "add":
                            resultado = calcbean.addition(a, b);
                            break;
                        case "sub":
                            resultado = calcbean.restar(a, b);
                            break;
                        case "mul":
                            resultado = calcbean.multiplicar(a, b);
                            break;
                        case "div":
                            if (b == 0) {
                                error = "No se puede dividir entre cero.";
                            } else {
                                resultado = calcbean.dividir(a, b);
                            }
                            break;
                        case "mod":
                            if (b == 0) {
                                error = "No se puede calcular módulo con divisor cero.";
                            } else {
                                resultado = calcbean.modulo(a, b);
                            }
                            break;
                        case "sqr":
                            resultado = calcbean.elevar(a);
                            break;
                        default:
                            error = "Operación no válida.";
                    }
                }
            }
        } catch (NumberFormatException e) {
            error = "Por favor, ingrese números enteros válidos.";
        }

        // Establecer atributos para enviar de vuelta al JSP
        if (resultado != null) {
            request.setAttribute("a", resultado);   // El resultado se muestra en el primer campo
            request.setAttribute("b", b);           // Se conserva el segundo número (puede ser null para cuadrado)
        } else {
            // Si hubo error, conservamos los valores ingresados para que el usuario los vea
            request.setAttribute("a", a);
            request.setAttribute("b", b);
        }
        request.setAttribute("op", op);             // Para mantener seleccionada la operación
        request.setAttribute("error", error);

        // Reenviar al JSP
        request.getRequestDispatcher("calcjsp.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet que maneja las operaciones de la calculadora";
    }
}