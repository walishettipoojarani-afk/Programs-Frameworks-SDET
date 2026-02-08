package Iterface;

public class StateRules implements InternationalRules{

	@Override
	public void greenLight()
	{
		System.out.println("Go green");
	}

	@Override
	public void redLight()
	{
		System.out.println("hold on Red");
	}
	
	public static void main(String[] args) 
	{
		StateRules irules = new StateRules(); 
		irules.greenLight();
		irules.redLight();
		irules.orangeLight();
	}

}
