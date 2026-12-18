package week2;

class vishwa{
    vishwa(){
        System.out.println("constructor is called");
    }

    int students;
    int teachers;
    void teaching(){
        System.out.println(teachers);
    }
}

public class mallareddyexample {
    public static void main(String[] args) {
        vishwa college=new vishwa();
        college.teachers=55;
        college.teaching();

    }
}
