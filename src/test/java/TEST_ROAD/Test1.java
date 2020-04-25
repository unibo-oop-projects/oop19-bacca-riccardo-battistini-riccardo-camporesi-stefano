package TEST_ROAD;

public class Test1{

    public static void main(String[] args) {
        Prova1 p = new Prova1();
        Prova2 p2 = new Prova2();
        p.inc();
        System.out.println(p2.get());
        p.inc();
        p2.inc();
        System.out.println(p2.get());
        
    }

}
