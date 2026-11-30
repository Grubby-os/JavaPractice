import java.util.*;

public class ClubMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        giveIntro();

        Club chess = new Club("Chess Club");
        Club robotics = new Club("Robotics Club");
        signUp(chess, new String[] {"Ana", "Ben", "Cy", "Dee", "Ana", "Eli", "Ben"});
        signUp(robotics, new String[] {"Dee", "Fay", "Ben", "Gus", "Cy", "Hal", "Fay"});
        System.out.println();
        System.out.println(chess);
        System.out.println(robotics);
        System.out.println();

        compareClubs(chess, robotics);
        lookupStudent(chess, robotics, console);
        collectDues(chess, robotics);

        console.close();
    }

    public static void giveIntro() {
        System.out.println("This program keeps the members of two school clubs in sets.");
        System.out.println("A student can sign up many times but is a member only once.");
        System.out.println();
    }

    // Signs up every name of the sign-up sheet. 
    // Prints "### already signed up for Chess Club." for a name that is a member already.
    public static void signUp(Club club, String[] names) {
        for (String name : names) {
            if (!club.join(name)) {
                System.out.println(name + " already signed up for " + club.getName() + ".");
            }
        }
    }

    // Prints the students in both clubs, in at least one club, and in only one of them, respectively.
    public static void compareClubs(Club first, Club second) {
        System.out.println("In both clubs: " + first.commonWith(second));
        System.out.println("In at least one club: " + first.allWith(second));
        System.out.println("Only in " + first.getName() + ": " + first.onlyHere(second));
        System.out.println("Only in " + second.getName() + ": " + second.onlyHere(first));

        Set<String> allStudents = first.allWith(second);
        System.out.println(allStudents.size() + " different students joined a club.");
        System.out.println();
    }

    // Asks for the name of a student and prints the clubs of the student.
    public static void lookupStudent(Club first, Club second, Scanner console) {
        System.out.print("Look up which student? ");
        String name = console.next();
        if (first.isMember(name) && second.isMember(name)) {
            System.out.println(name + " is in " + first.getName() + " and " + second.getName() + ".");
        } else if (first.isMember(name)) {
            System.out.println(name + " is in " + first.getName() + ".");
        } else if (second.isMember(name)) {
            System.out.println(name + " is in " + second.getName() + ".");
        } else {
            System.out.println(name + " is in no club.");
        }
        System.out.println();
    }

    // Removes the members who did not pay the dues from both clubs and prints the clubs.
    public static void collectDues(Club first, Club second) {
        Set<String> paid = new TreeSet<String>(Arrays.asList("Ana", "Cy", "Dee", "Fay", "Gus"));
        System.out.println("The students who paid the dues: " + paid);
        
        int firstRemoved = first.removeUnpaid(paid);
        System.out.println(firstRemoved + " members of " + first.getName() + " did not pay and were removed");
        int secondRemoved = second.removeUnpaid(paid);
        System.out.println(secondRemoved + " members of " + second.getName() + " did not pay and were removed");

        System.out.println(first);
        System.out.println(second);
    }
}