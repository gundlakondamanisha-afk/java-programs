package weekk4;

class GrandMother {
    void chubby() {
        System.out.println("chubbiness");
    }
}

class Mother extends GrandMother {

}

class harsh extends Mother {
    void chubby() {
        System.out.println("more chubby");
    }
}

public class FamilyEx {
    public static void main(String[] args) {
        harsh obj = new harsh();
        obj.chubby();
    }
}