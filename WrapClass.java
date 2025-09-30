package javaPack;

public class WrapClass 
{
	public WrapClass()
	{
		String strNumber = "25";
		Integer number = Integer.parseInt(strNumber);
		System.out.println("Number: " + number);
		
		int primitiveInt = 10;
		Integer wrappedInt = primitiveInt;
		System.out.println("Wrapped Integer: " + wrappedInt);
		
		Integer a = 2;
		Integer b = 3;
		System.out.println("Sum: " + (a + b));
	}
}
