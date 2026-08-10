public class Student {

    private int id;
    private String name;
    private String department;
    private int age;

    private double marks1;
    private double marks2;
    private double marks3;


    public Student(int id, String name, String department,
                   int age, double marks1,
                   double marks2, double marks3) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;

        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }


    public int getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public String getDepartment() {
        return department;
    }


    public int getAge() {
        return age;
    }


    public double getAverage() {

        return (marks1 + marks2 + marks3) / 3.0;

    }


    public char getGrade() {

        double average = getAverage();

        if (average >= 90)
            return 'A';

        else if (average >= 80)
            return 'B';

        else if (average >= 70)
            return 'C';

        else if (average >= 60)
            return 'D';

        else
            return 'F';
    }


    public void displayStudent() {

        System.out.println("--------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Department   : " + department);
        System.out.println("Age          : " + age);

        System.out.printf(
            "Average      : %.2f%n",
            getAverage()
        );

        System.out.println("Grade        : " + getGrade());

    }
}