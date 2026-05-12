package fp26.iobeispiele;

class Ausnahme extends Exception {
    Ausnahme(String s) { super(s); } }

public class AdamRiese {
    static int divide(int a, int b) throws Ausnahme {
        if (b == 0)
            throw new Ausnahme("Division durch 0");
        else return a/b;
    }

    public static void main(String argv[]) {
        try {
            int x=0;
            AdamRiese.divide(80, x);
            x=x+1;
        } catch (Ausnahme a) {
            System.out.println(a.getMessage());
        } }

}


