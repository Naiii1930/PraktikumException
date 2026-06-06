package percobaan8;

public class utama {

    public static void main(String[] args) {

        test3 o = new test3();

        o.methodA();

        try {
            o.methodB();
        }
        catch(Exception e) {
            System.out.println("Error di Method B");
        }
        finally {
            System.out.println("Ini selalu dicetak");
        }
    }
}