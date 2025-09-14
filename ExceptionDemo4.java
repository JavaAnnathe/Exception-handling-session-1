
public class ExceptionDemo4 {
	
	public void findSquare(int i){
		
		if(i==0){
			
			ArithmeticException a = new ArithmeticException();
			throw a;
		}
		
		int s= i*i;
		System.out.println("Square:"+s);
	}
	

	public static void main(String[] args) {
		
		ExceptionDemo4  ex1 = new ExceptionDemo4();
		
		ex1.findSquare(0);
		

	}

}
