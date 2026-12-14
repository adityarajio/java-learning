import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        // Lamda expressions
        // we want to do a behaviour without creating any object and that is why lamda
        // expressions and functional interfaces came
        // basically we want to give a behaviour/logic importance
        // in a method till now we only know we can pass variable as argument not
        // behavior but what if we wanted to pass behaviour or function

        // comparator interface -> class sorting behaviour outside of class
        List<Student> list = new ArrayList<>();
        list.add(new Student("Aditya", 101, 87));
        list.add(new Student("Rohit", 102, 83));
        list.add(new Student("Rohan", 103, 89));
        list.add(new Student("Sonu", 104, 92));

        // Comparator<Student> c1 = new sortByName();
        // Comparator<Student> c2 = new sortByMarks();
        // Comparator<Student> c3 = new sortByRollNo();

        // functional interface -> interface with have only one abstract method

        // Collections.sort(list, new Comparator<Student>() {
        //     @Override
        //     public int compare(Student s1, Student s2) {
        //         return s1.name.compareTo(s2.name);
        //     }
        // });


        // lambda functions

        Collections.sort(list, (s1, s2) -> s1.marks-s2.marks);
        
        for (Student s : list) {
            System.out.println(s.name + ", " + s.rollNo + ", " + s.marks);
        }
    }

}
// Anonymous class

// class sortByName implements Comparator<Student> {
//     @Override
//     public int compare(Student s1, Student s2) {
//         return s1.name.compareTo(s2.name);
//     }
// }

// class sortByRollNo implements Comparator<Student> {
//     @Override
//     public int compare(Student s1, Student s2) {
//         return s1.rollNo - s2.rollNo;
//     }
// }

// class sortByMarks implements Comparator<Student> {
//     @Override
//     public int compare(Student s1, Student s2) {
//         return s1.marks - s2.marks;
//     }
// }

class Student {
    int marks;
    String name;
    int rollNo;

    Student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}

/* Lambda Expressions

1. Multiple parameters
(x, y) -> x + y // also called as target typing when java already knows context like s1 and s2 are of which object

2. single parameter

x -> x*x

3. no parameter

() -> System.out.println("Hello");

4. Multiline lambda 

(a, b) -> {
    int sum = a+b;
    return sum;
}

*/