import java.util.*;

// A roster of students. The students are stored in ONE ArrayList of type Student, so the list can hold
// Student, GraduateStudent and DoctoralStudent objects together and grows by itself as students are added.
public class Roster {
    private ArrayList<Student> students;   // every student of the roster

    // Constructs an empty roster.
    public Roster() {
        students = new ArrayList<Student>();
    }

    // Adds a student at the end of the roster.
    public void add(Student student) {
        if (student == null) {
            throw new NullPointerException();
        }
        students.add(student);
    }

    // Returns the number of students in the roster.
    public int size() {
        return students.size();
    }

    // Returns the first student with the given name (ignoring upper and lower case), or null if there is none.
    public Student find(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }

    // Removes the student with the given name. Returns true if a student was removed, false if the name was not found.
    public boolean removeByName(String name) {
        Student student = find(name);

        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    // Returns a NEW list that holds only the students whose level equals the given level, such as "Graduate".
    // The roster itself is not changed. A DoctoralStudent has the level "Doctoral", so it is not a "Graduate" here.
    public ArrayList<Student> getByLevel(String level) {
        ArrayList<Student> result = new ArrayList<Student>();

        for (Student student : students) {
            if (student.getLevel().equals(level)) {
                result.add(student);
            }
        }
        return result;
    }

    // Removes every student that is not in good standing (see isGoodStanding) and returns how many were removed.
    public int removeNotInGoodStanding() {
        int removed = 0;

        for (int i = students.size() -1; i >= 0; i--) {
            if (!students.get(i).isGoodStanding()) {
                students.remove(i);
                removed++;
            }
        }
        return removed;
    }

    // Returns the average of the GPA of all students, or 0.0 if the roster is empty.
    public double averageGPA() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;

        for (Student student : students) {
            total += student.getGPA();
        }
        return total / students.size();
    }

    // Prints one line per student: name, level, GPA and minimum GPA, and for a graduate or doctoral student
    // the thesis topic. The same calls work for every kind of student; each object answers for itself.
    public void printReport() {
        System.out.printf("%-10s %-10s %5s %5s  %s%n", "Name", "Level", "GPA", "Min", "Thesis topic");
        System.out.println("------------------------------------------------");
        
        for (Student student : students) {
            System.out.printf("%-10s %-10s %5.2f %5.2f",
                    student.getName(), student.getLevel(),
                    student.getGPA(), student.getMinGPA());
            
            if (student instanceof GraduateStudent) {
                GraduateStudent graduate = (GraduateStudent) student;
                System.out.print("  " + graduate.getThesisTopic());
            }
            System.out.println();
        }
    }
}