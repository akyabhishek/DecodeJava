package oops.access.library;

// An access modifier sets which other classes may use a member.
// public: any class. protected: this class, the same package, and subclasses.
// no modifier: this package only. private: this class only.
public class LibraryItem {
    public String title = "public title";
    protected String shelf = "protected shelf";
    String code = "package code";
    private String secret = "private secret";

    public String readTitle() {
        return title;
    }

    protected String readShelf() {
        return shelf;
    }

    String readCode() {
        return code;
    }

    private String readSecret() {
        return secret;
    }

    // Callers cannot read secret. A public method can still return its value.
    public String revealSecret() {
        return readSecret();
    }
}
