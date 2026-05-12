package fp26.iobeispiele;

class NegAusnahme extends Ausnahme {
    NegAusnahme(String s) { super(s); } }


public class EvaZwerg {
    static int divide(int a, int b) throws Ausnahme {
        if (b == 0)
            throw new Ausnahme("Division durch 0");
        else if ((b < 0) || (a < 0))
            throw new NegAusnahme("Division nur für positive Zahlen erlaubt");
        else return a / b;
    }

    static void test() throws Ausnahme {
        try {
            int x = -1;
            EvaZwerg.divide(80, x);
        } catch (NegAusnahme da) {
            System.out.println(da.getMessage());
        }
    }


    public static void main(String argv[]) {
        try {
            test();
        } catch (Ausnahme a) {
            System.out.println(a.getMessage());
        }

    }
}

