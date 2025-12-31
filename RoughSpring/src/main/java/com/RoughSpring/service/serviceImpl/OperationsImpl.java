package com.RoughSpring.service.serviceImpl;

import com.RoughSpring.service.Operations;
import org.springframework.stereotype.Service;

@Service
public class OperationsImpl implements Operations {


    @Override
    public double add(double a, double b) {
        return a+b;
    }

    @Override
    public double sub(double a, double b) {
        return a-b;
    }

    @Override
    public double mul(double a, double b) {
        return a*b;
    }

    @Override
    public double div(double a, double b) {

            if(b==0){
                throw new ArithmeticException();
            }
            return a/b;

    }


}
