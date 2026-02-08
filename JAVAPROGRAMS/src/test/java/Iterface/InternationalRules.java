package Iterface;

public interface InternationalRules 
{
	//im just giving rules/methods/contract to the implemented class to implement the methods
	public void greenLight();
	void redLight(); //abstract method - no access modifier mentioned
	default void orangeLight()
	{
		System.out.println("get set gooo");
	}
}
