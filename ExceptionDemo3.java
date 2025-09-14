
public class ExceptionDemo3 {

	public static void main(String[] args) {
		//no exception
		try{
			
			int i=5;
			int j=5;
			int k=i/j;			
		}
		catch(Exception e){
			System.out.println("Inside catch block 1");
		}
		finally{
			
			System.out.println("Inside finally block 1");
		}
		
		//exception is thrown and we corresponding catch block
		try{
			
			int i=5;
			int j=0;
			int k=i/j;
			}
		catch(ArithmeticException e){
			System.out.println("Inside catch block 2");
		}
		finally{
			
			System.out.println("Inside finally block 2");
		}
		//Exception is thrown but no corresponding catch block
		try{
			
			int a[]={1,2};
			
			int m=a[10];//ArrayIndexOutBoundsException
				
		}
		catch(ArithmeticException e){
			System.out.println("Inside catch block 3");
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Inside 2nd catch block "+e);
		}
		finally{
			
			System.out.println("Inside finally block 3");
		}
	}

}
