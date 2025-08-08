
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String s1=sc.nextLine();
		int feq[]=new int[26];
		if(s.length()!=s1.length()){
		    System.out.print("not anagram");
		    return;
		}
		
		for(int i=0;i<s.length();i++){  // MOST importANSE FEQUENCE COUNT
		    feq[s.charAt(i)-'a']++;
		    feq[s1.charAt(i)-'a']--;
		    
		}
		
		for(int i=0;i<feq.length;i++){
		    if(feq[i]!=0){
		       
		        System.out.print("not anagram");
		        return;
		    }
		}
		System.out.print("anagram");
		
		
		
		
	}
}
