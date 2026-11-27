//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 6
//TASK 6.2: Student.

public class Student {
    private String name;
    private int id;
    private double score;

    public Student(String name, int id, double score) {
        this.name = name;
        this.id = id;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getScore() {
        return score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String toString() {
        return "Student [Name: " + name + ", ID: " + id + ", Score: " + score + "]";
    }
}
public class TestStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Addas", 101, 85);
        Student s2 = new Student("Chike", 102, 72);
        Student s3 = new Student("Faith", 103, 90);
        Student s4 = new Student("Emma", 104, 65);
        Student s5 = new Student("Nwukabu", 105, 78);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
}