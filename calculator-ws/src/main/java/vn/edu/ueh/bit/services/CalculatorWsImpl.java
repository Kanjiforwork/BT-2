package vn.edu.ueh.bit.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(endpointInterface = "vn.edu.ueh.bit.services.CalculatorWs")
public class CalculatorWsImpl implements CalculatorWs {

    @WebMethod
    public int add(int num1, int num2) {
        return num1 + num2;
    }

    @WebMethod
    public int subtract(int num1, int num2) {
        return num1 - num2;
    }

    @WebMethod
    public int multiply(int num1, int num2) {
        return num1 * num2;
    }

    @WebMethod
    public double divide(int num1, int num2) {
        if (num2 == 0) throw new ArithmeticException("Cannot divide by zero");
        return (double) num1 / num2;
    }
}
