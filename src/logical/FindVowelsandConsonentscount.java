package logical;

import java.util.Arrays;
import java.util.List;

public class FindVowelsandConsonentscount {
public static void main(String[] args) {
	String name="Your Java Stop";
	
	for( int i=0;i<name.length();i++) {
		
		
		 char ch=name.charAt(i);
		//System.out.println(ch);
		
		
  if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
	  
	System.out.println("String voewls...."+ch);
	
}
  
  if(ch!='a'||ch!='e'||ch!='i'||ch!='o'||ch!='u') {
	  
		System.out.println("String consonents...."+ch);
		
	}
		
	}
	
	
}
}
