package Session13.BTVN.b5.model;

public class Student {
    //A.
    private static int regularId=1;
    private int id;
    private String name;
    private double gpa;
    //B.
    public Student() {
    }
    public Student(String name, double gpa) {
        this.id=regularId++;
        this.name = name;
        this.gpa = gpa;
    }
    //C.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    //D.
    public void printData() {
        System.out.println("[" + "ID=" + id + ", Tên=" + name + ", GPA=" + gpa + ']');
    }
}
