
public class ExceptionDemo2 {

	public static void main(String[] args) {
		try{
		int i=5;
		
		int j =0;
		
		int k=i/j;
			
		System.out.println("Will it be printed?");
		}
		catch(ArithmeticException e){
			
			System.out.println("inside catch block");
		}
		System.out.println("After catch block");
	}

}
