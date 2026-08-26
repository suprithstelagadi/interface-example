package inf1;

public class Imple implements Iswitch, Iregulator {
    @Override
    public void switchon() {
        System.out.println("fan on");
    }

    @Override
    public void switchof() {
        System.out.println("fan off");
    }

    @Override
    public void incspeed() {
        System.out.println("fan speed incrases");
    }

    @Override
    public void decspeeed() {
        System.out.println("fan speed decrease");
    }
}
