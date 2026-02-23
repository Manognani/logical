package logical;

public class Stringpalindrome {
	public static void main(String[] args) {
		String name="level";
		String reverse="";
		   for(int i=name.length()-1;i>=0;i--) {
			  // System.out.println(name.charAt(i));
			   reverse=reverse+name.charAt(i);
		   }
		  // System.out.println(reverse);
		   
		   if(name.equals(reverse)) {
			   System.out.println("String palindrome");
		   }else {
			   System.out.println("String not palindome");
		   }
			   
		
	}
   

}
