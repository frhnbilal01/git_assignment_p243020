package git_assignment_p243020;
public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "101", new int[]{80, 90, 85});
        Student s2 = new Student("Sara", "102", new int[]{70, 75, 80});
        Student s3 = new Student("Ahmed", "103", new int[]{95, 88, 92});

        System.out.println(s1.getName() + ": " + s1.average());
        System.out.println(s2.getName() + ": " + s2.average());
        System.out.println(s3.getName() + ": " + s3.average());
    }
}
