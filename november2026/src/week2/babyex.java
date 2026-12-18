package week2;

import java.util.Arrays;

class baby{
    String name;
    int age;
    baby(String name){
        this.name=name;
    }
    void cry(){
        System.out.println("baby is crying");
    }
}


public class babyex {
    public static void main(String[] args) {
        baby obj=new baby("harsh");
        obj.name="harsh";
        System.out.println(obj.name);
    }
}
