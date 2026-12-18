package week5;

import java.util.Arrays;

class mat{
    int add(int a, int b){
        return a + b;


    }
    int add(int a, int b, int c){
        return   a +  b + c;

    }
}

public class polymorphismex {
    static void main(String[] args) {
        mat obj = new mat();
        int res1 = obj.add(10,20);
        int res2 = obj.add(10,20,30);
        System.out.println(res1);
        System.out.println(res2);

    }
}
/*
should be same
return type should be same
no of parameters should be same
Polymorphism - 2 types
Compile Time Polymorphism (method overloading)
Runtime Polymorphisms (method overiding)

CompileTime Polymorphism (method overloading)
---------------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different
---------------------------------------------
Runtime Polymorphisms (method overiding)
multiple classes
method name should be same

 */

