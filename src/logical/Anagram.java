package logical;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {       // car-arc,top-pot,race-care,begin-being.
		String name1="begin";
		String name2="being";
		if(name1.length()==name2.length()) {        // length equal or not.
			char[] ch1=name1.toCharArray();         // ['b','e','g','i','n'] words to charecters
			char[] ch2=name2.toCharArray();         // ['b','e','i','n','g'] words to charecters
			Arrays.sort(ch1);;                      // sorting b,e,g,i,n of ch1.
			Arrays.sort(ch2);                       // sorting b,e,g,i,n.
			boolean result=Arrays.equals(ch1, ch2);
			if(result) {
				System.out.println("it is Anagram....");
			}else {
				System.out.println("it is not Anagram...");
			}
			
		}else {
			System.out.println("it is not Anagram......");
		}
		
	}

}
