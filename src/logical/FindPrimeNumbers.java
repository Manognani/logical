package logical;


public class FindPrimeNumbers {
				
	public void evenoddnumbers() {
	int arr[]= {1,2,3,4,8,7,10,12};
	
	for(int i=0;i<arr.length;i++) {
		
	System.out.println(arr[i]);
	
		if(arr[i]%2==0) {
			
	System.out.println("Even numbers"+arr[i]);
	
	}else {
		
	System.out.println("Odd numbers"+arr[i]);
					      
	}
				      
	   }
			}
public void PrimeNumbers() {
	
}	
			
	
	
		
	
	public static void main(String[] args) {
	FindPrimeNumbers p=new FindPrimeNumbers();
		p.evenoddnumbers();
		//p.PrimeNumbers();
	
	
	
	
	
	
	
	}	
}
