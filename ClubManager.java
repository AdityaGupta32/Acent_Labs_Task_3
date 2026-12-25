import java.util.List;

public class ClubManager {
    static abstract class Member {
        private final String name; // encapsulated: read only through getName()

        Member(String name) {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
            this.name = name;
        }

        String getName() { return name; }
        abstract String role();
        abstract String responsibility();
        boolean canApproveEvents() { return false; }
        boolean canHandleMoney() { return false; }
    }

    static class President extends Member {
        President(String name) { super(name); }
        @Override String role() { return "President"; }
        @Override String responsibility() { return "Leads the club"; }
        @Override boolean canApproveEvents() { return true; }
    }

    static class Treasurer extends Member {
        Treasurer(String name) { super(name); }
        @Override String role() { return "Treasurer"; }
        @Override String responsibility() { return "Manages the budget"; }
        @Override boolean canHandleMoney() { return true; }
    }

    static class Volunteer extends Member {
        Volunteer(String name) { super(name); }
        @Override String role() { return "Volunteer"; }
        @Override String responsibility() { return "Helps run events"; }
    }

    public static void main(String[] args) {
        List<Member> members = List.of(
            new President("Aisha"), new Treasurer("Rohan"),
            new Volunteer("Meera"), new Volunteer("Kabir"));

        System.out.printf("%-8s %-10s %-20s %-8s %s%n", "Name", "Role", "Responsibility", "Approve", "Money");
        for (Member m : members) { // polymorphism: each object answers in its own way
            System.out.printf("%-8s %-10s %-20s %-8s %s%n", m.getName(), m.role(), m.responsibility(),
                m.canApproveEvents() ? "Yes" : "No", m.canHandleMoney() ? "Yes" : "No");
        }
    }
}
