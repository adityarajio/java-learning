import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Aditya", 96));
        list.add(new Student("Rohit", 86));
        list.add(new Student("Rohan", 67));
        list.add(new Student("Monu", 86));
        Collections.sort(list); // ascending order
        // Collections.reverse(list);

        System.out.println(list);
        // List<Integer> list2 = new ArrayList<>();
        // list2.add(10);
        // list2.add(5);
        // list2.add(25);
        // Collections.sort(list2);
        // System.out.println(list2);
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
        else if(this.name.equals(other.name)) return this.name.compareTo(other.name);
        else return 0;

        
        // return other.marks - this.marks;
    }
}

// this.marks - other.marks;
// < 0 -> this.marks, other.marks;
// > 0 -> other.marks, this.marks;

// Dangers of 0 return
// data loss

// if a.compareTo(b)==0 then a.equals(b) should also be true this is your responsibility