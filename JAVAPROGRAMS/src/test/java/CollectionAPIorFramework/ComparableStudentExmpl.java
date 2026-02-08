package CollectionAPIorFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Studen implements Comparable<Studen>
{
	int id;
	String name;
	public Studen(int id, String name)
	{
		this.id = id;
		this.name = name;
	}
//toString() method is used to print objects as it is 	
	public String toString()
	{
		return "Student [ID= " + id + ", NAME= " + name + "]";
	}
	public int compareTo(Studen that)
	{
		if(this.id > that.id)
			return 1;
		else 
			return -1;
	}
}
public class ComparableStudentExmpl 
{
	public static void main(String[] args) 
	{
		//need to create object for student class
		//below is the Normal way to create object
			//Student s = new Student(1,"A");
			//stud.add(s);
		//this is also 1 way to create object and add values directly
		List<Studen> studs = new ArrayList<>();
			studs.add(new Studen(26,"Chikkoo"));
			studs.add(new Studen(30,"Mango"));
			studs.add(new Studen(13,"Grapes"));
			studs.add(new Studen(61,"Orange"));
			studs.add(new Studen(98,"Papaya"));
			Collections.sort(studs);
			for(Studen s : studs)
			System.out.println(s);
	}

}
