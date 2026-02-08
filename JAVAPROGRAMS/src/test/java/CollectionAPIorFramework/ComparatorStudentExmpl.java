package CollectionAPIorFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student
{
	int age;
	String name;
//creating constructor so that it will be called when objects are created
	public Student(int age, String name) 
	{
		this.age = age;
		this.name = name;
	}
//toString() method is used to print objects as it is 	
	public String toString() 
	{
		return "Student [age=" + age + ", name=" + name + "]";
	};
}
public class ComparatorStudentExmpl 
{
	public static void main(String[] args) 
	{
	// Create Student class to hold both id and name
		List<Student> stud = new  ArrayList<Student>();
	//need to create object for student class
	//below is the Normal way to create object
		//Student s = new Student(1,"A");
		//stud.add(s);
	//this is also 1 way to create object and add values directly
		stud.add(new Student(12, "Papaya"));
		stud.add(new Student(71, "Mango"));
		stud.add(new Student(25, "Kiwi"));
		stud.add(new Student(38, "Melon"));
		stud.add(new Student(97, "Apple"));
		for(Student s : stud)
		System.out.println(s);
		
		Comparator<Student> c = new Comparator<Student>()
		{
			public int compare(Student i, Student j) 
			{
				if(i.age > j.age)
					return 1;
				else
					return -1;
			}
		};
	//Below applying lambda expression and ternary operator bcoz Comparator is *Functional Interface*
		Comparator<Student> c1 = (Student i, Student j) -> i.age > j.age?1:-1;	
		Collections.sort(stud, c1);
		for(Student s1 : stud)
		System.out.println("After sorting: " + s1);
		
	}
}
