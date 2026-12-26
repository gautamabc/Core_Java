package basicconcept;

public class LocalVariable {
	static int b = 9;
	public static void  main(String[] ards) {  // variable create here are local variable can be accessed in this method 
		int a = 20;
		System.out.println(a);
		System.out.println(b);
		
		{   // this is  a block seprate 
			int c = 3;   // it can use variable if this block is create inside of some method
			System.out.println(c);
			System.out.println("hey its me " + a);
		}
	}
}
