public class ConstructorChaining {
    static class Student {
        String name;
        int age;
        String course;

        // Constructor 1: no-arg
        Student() {
            this("Unknown", 18); // calls Constructor 2
            System.out.println("No-arg constructor called");
        }

        // Constructor 2: 2-arg
        Student(String name, int age) {
            //this(name, age, "Not Enrolled"); // calls Constructor 3
            this.name = name;
            this.age = age;
            this.course = "Not Enrolled";
            System.out.println("2-arg constructor called");
        }

        // Constructor 3: 3-arg (does the actual work)
        Student(String name, int age, String course) {
            this.name = name;
            this.age = age;
            this.course = course;
            System.out.println("3-arg constructor called");
        }
    }

        public static void main(String[] args) {
            Student s1 = new Student();
        }
    }

