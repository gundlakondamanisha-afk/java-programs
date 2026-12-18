package week5;

class SireeshaDad {
    void laddu() {
        System.out.println("SireeshaDad Won");
    }

}

class Sireesha extends SireeshaDad {

}


public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        SireeshaDad obj1 = new SireeshaDad();
//        Sireesha obj2 = new Sireesha();

        SireeshaDad obj = new Sireesha();
        obj.laddu();

    }
}

/*
SireeshaDad obj = new Sireesha();
reference              actual object
 */
