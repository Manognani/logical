package logical;

public class FindCommonElementsFromArrays {
	public static void main(String[] args) {
		int arr1[]= {10,30,40,80,90};
		
		int arr2[]= {20,30,60,70,50,80};
		
		for(int i=0;i<arr1.length;i++) { // arr1 10 30 40 80 90 
			
		for(int j=0;j<arr2.length;j++) { // arr2 20 30 60 70 50 80
				
			if(arr1[i]==arr2[j]) { // it will itetare the loop untill array1 element matches with arrat2 element. 
	// 10==20,10==30,10==60,10==70,10==50;10==80
	// 30==20,30==30, condition true iteration break.
	// 40==20,40==30,40==60,40==70,40			
				
					
		 System.out.println(arr1[i]);
		 
		       break;
			
		}
		
			
		}
		 
		 }
		
	}

}
