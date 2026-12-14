import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Demo2 {
    public static void main(String[] args) {
        Student s1 = new Student("Aditya", 95);
        Student s2 = new Student("Rohit", 95);
        TreeSet<Student> set = new TreeSet<>();
        set.add(s1);
        set.add(s2);
        System.out.println(set.size());
    }
}

class Student implements Comparable<Student>{
    String name;
    int marks;

    @Override
    public String toString() {
        return this.name + "-" + this.marks;
    }
    Student(String name, int marks){
        this.name = name;
        this.marks = marks;
    }
    @Override
    public int compareTo(Student other) {
        if(this.marks!= other.marks)
        return this.marks - other.marks;
        else return this.name.compareTo(other.name);
    }
}
