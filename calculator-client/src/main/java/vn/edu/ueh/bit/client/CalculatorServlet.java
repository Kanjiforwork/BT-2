package vn.edu.ueh.bit.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebServiceException;

import javax.xml.namespace.QName;
import java.io.IOException;
import java.net.URL;

@WebServlet("/calculate")
public class CalculatorServlet extends HttpServlet {

    private static final String WSDL_URL = "http://localhost:8080/calculator-ws/calculatorWebService?wsdl";
    private static final String NAMESPACE = "http://services.bit.ueh.edu.vn/";
    private static final String SERVICE_NAME = "CalculatorWsImplService";
    private static final String PORT_NAME = "CalculatorWsImplPort";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String num1Str = req.getParameter("num1");
        String num2Str = req.getParameter("num2");
        String operation = req.getParameter("operation");

        String result;
        try {
            int num1 = Integer.parseInt(num1Str);
            int num2 = Integer.parseInt(num2Str);

            URL wsdlUrl = new URL(WSDL_URL);
            QName serviceName = new QName(NAMESPACE, SERVICE_NAME);
            Service service = Service.create(wsdlUrl, serviceName);

            QName portName = new QName(NAMESPACE, PORT_NAME);
            CalculatorWs calculator = service.getPort(portName, CalculatorWs.class);

            switch (operation) {
                case "add":
                    result = num1 + " + " + num2 + " = " + calculator.add(num1, num2);
                    break;
                case "subtract":
                    result = num1 + " - " + num2 + " = " + calculator.subtract(num1, num2);
                    break;
                case "multiply":
                    result = num1 + " × " + num2 + " = " + calculator.multiply(num1, num2);
                    break;
                case "divide":
                    result = num1 + " ÷ " + num2 + " = " + calculator.divide(num1, num2);
                    break;
                default:
                    result = "Invalid operation";
            }
        } catch (NumberFormatException e) {
            result = "Error: Please enter valid numbers";
        } catch (WebServiceException e) {
            result = "Error: Cannot connect to web service - " + e.getMessage();
        } catch (ArithmeticException e) {
            result = "Error: " + e.getMessage();
        } catch (Exception e) {
            result = "Error: " + e.getMessage();
        }

        req.setAttribute("result", result);
        req.setAttribute("num1", num1Str);
        req.setAttribute("num2", num2Str);
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
