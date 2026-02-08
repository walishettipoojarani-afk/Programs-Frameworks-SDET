package Enums;

enum laptop
{
	Mac(2000),HP(1100),Dell,Lenovo(1000); //not mentioned price for dell
	private int price;
	private laptop() //created concrete constructor
	{
		this.price = 500; // Explicitly setting Laptop price to 500 
	}
	private laptop(int price) //created parameterized constructor
	{
		this.price = price;
	}
	public int getPrice() //getter setter methods to set the price for dell 
	{
		return price;
	}
	public void setPrice(int price)
	{
		this.price = price;
	}
}
public class EnumEXMPL 
{
	public static void main(String[] args) 
	{
		for(laptop lap : laptop.values()) //directly instantiating object inside for loop
		{
			System.out.println("Laptop: " + lap + ", Price " + lap.getPrice());
		}
	}
}
