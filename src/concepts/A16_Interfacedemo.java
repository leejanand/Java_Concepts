package concepts;


	
interface shape
{
	int length=10;
	int width=20;
	
	void circle();				//-- abstract method
	default void square()		//-- deafult method
	{
		System.out.println("square");
	}
	static void rectangle()		//-- static method
	{
		System.out.println("rectangle");
	}
}

public class A16_Interfacedemo implements shape 
{
	void triangle()
	{
	System.out.println("triangle");
	}

	public static void main(String[] args) 
	{
		
		A16_Interfacedemo Csh = new A16_Interfacedemo();
		Csh.circle();
		Csh.square();
		shape.rectangle();     // using interface we can access static method
		Csh.triangle();
		
		shape sh = new A16_Interfacedemo();
		sh.circle();
		sh.square();
		shape.rectangle();
		
	}

	@Override
	public void circle() {
		
		System.out.println("circle");
	}

}
