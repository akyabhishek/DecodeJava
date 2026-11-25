package oops.nested;

// A nested class is a class declared inside another type.
// Where it is declared decides whether it has an outer object and which variables it can read.
public class NestedDemo {
    private final String label = "outer";

    // Member class: each instance is tied to one NestedDemo, so it can read label.
    class Inner {
        String value() {
            return label;
        }
    }

    // Static nested class: no outer object, so it cannot read label.
    static class Nested {
        String value() {
            return "static nested";
        }
    }

    void showLocal() {
        final String localText = "local";
        // Local class: declared inside a method. It can read localText because that variable is final or effectively final.
        class Local {
            String value() {
                return localText;
            }
        }
        System.out.println(new Local().value());
    }

    void showAnonymous() {
        // Anonymous class: a subclass with no name, written at the new expression. This one implements Job.
        Job job = new Job() {
            @Override
            public String value() {
                return label;
            }
        };
        System.out.println(job.value());
    }

    public static void main(String[] args) {
        // An inner object needs the outer instance: demo.new Inner().
        // A static nested class is created on its own: new Nested().
        NestedDemo demo = new NestedDemo();
        System.out.println(demo.new Inner().value());
        System.out.println(new Nested().value());
        demo.showLocal();
        demo.showAnonymous();
    }
}

// The type implemented by the anonymous class above. It has one method and no fields.
interface Job {
    String value();
}
