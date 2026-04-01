package vn.edu.ueh.bit.client;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(name = "CalculatorWs", targetNamespace = "http://services.bit.ueh.edu.vn/")
public interface CalculatorWs {
    @WebMethod
    int add(int num1, int num2);

    @WebMethod
    int subtract(int num1, int num2);

    @WebMethod
    int multiply(int num1, int num2);

    @WebMethod
    double divide(int num1, int num2);
}
