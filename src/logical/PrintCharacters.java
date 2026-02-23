package logical;

public class PrintCharacters {
	public static void main(String[] args) {
		String val="Your Java Stop";
		int count=0;
		for(int i=0;i<val.length();i++) {
			// System.out.println(val.charAt(i));  // print characters using charAt(); string method to print one by one.
			
		   char	ch=val.charAt(i);
		   if(ch=='a') {
			 // System.out.println(ch);   // to print 'a' characters in string.
			   count++;
			   //System.out.println(count);  
		   }
		   
		}
		 System.out.println(count);      // count of a.
		String [] words=val.split(" ");
		for(int i=0;i<words.length;i++) {   //split the statement.break the statement 
			System.out.println(words[i]);
		}
		
	}

}
