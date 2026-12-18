package week2;
class chatbhandar{
    chatbhandar(){

    }
    int puri;
    int katlet;

    void katletmaking(){
        System.out.println(puri);
    }
    void purimaking(){
        System.out.println(katlet);
    }
}
public class panipuriexample {
    public static void main(String[] args) {

        chatbhandar obj=new chatbhandar();
        obj.puri=10;
        obj.katlet=20;
        obj.katletmaking();
        obj.purimaking();

    }
}
