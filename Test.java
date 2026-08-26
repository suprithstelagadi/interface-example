package inf1;

public class Test {
    public static void main(String[] args) {
        Iswitch is = new Imple();

        is.switchon();
        is.switchof();

       // is.incspeed();  gives error


       Iregulator ir = new Imple();
       
       ir.incspeed();
       ir.decspeeed();
    }
}

// problem is that waste of memory .. double ref variable and double objects are created so 