package Enums;

enum Color //Color is a class here
{
RED, GREEN, BLUE; //these are all objects of the class Color //*also called named constants*
} 
		//For every constants we hv to create separate object
public class Enums 
{
	public static void main(String[] args) 
	{
		Color red = Color.RED; //as Color is class so creating object of the class here
		Color copy = red; // Reference the same instance
		System.out.println(copy); // Output: RED
		Color green = Color.GREEN;
		System.out.println(green); // Output: GREEN
		Color blue = Color.BLUE;
		System.out.println(blue); // Output: Blue
		System.out.println(blue.ordinal());//which gives index number of the blue color -> 2
		Color[] all = Color.values();
		for( Color a : all)
		{
			System.out.println("Constants : " + a + ", Index num: " + a.ordinal());
		}
		//Color c = new Color(); //cannot create new instance (cannot instantiate)
	}
}
