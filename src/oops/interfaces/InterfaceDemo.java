package oops.interfaces;

// report.run() is the class override. Printable.mark is static, so the call is on the interface.
public class InterfaceDemo {
    public static void main(String[] args) {
        Report report = new Report();
        report.run();
        System.out.println(Printable.mark("ok"));
    }
}
