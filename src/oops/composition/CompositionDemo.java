package oops.composition;

// The laptop asks its battery for a status. The squad asks each stored player for a name.
public class CompositionDemo {
    public static void main(String[] args) {
        Laptop laptop = new Laptop(new Battery(80));
        System.out.println(laptop.status());

        Squad squad = new Squad();
        squad.add(new Player("Asha"));
        squad.add(new Player("Ravi"));
        System.out.println(squad.names());
    }
}
