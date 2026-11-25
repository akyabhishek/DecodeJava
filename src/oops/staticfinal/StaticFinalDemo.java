package oops.staticfinal;

// Counter.created() is static, so the call uses the class rather than one object's id.
// printId() is inherited by SubCounter and still prints that object's own id.
public class StaticFinalDemo {
    public static void main(String[] args) {
        Counter first = new Counter();
        SubCounter second = new SubCounter();

        first.printId();
        second.printId();
        System.out.println(second.label());
        System.out.println(Counter.created());
        System.out.println(new Converter().square(5));
    }
}
