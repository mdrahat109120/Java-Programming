import java.util.Scanner;
public class medha{
  public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  String s1 = "This is CSE123";
  for(int i=0; i<s1.length(); i++){
    if(s1.charAt(i)>='a' && s1.codePointAt(i)<='z'){
      System.out.println(i+" "+s1.charAt(i));
      
  
  //System.out.println(s1.codePointAt(0));
 // char c='A';
  //System.out.println((int)c);
  // for(int i=0; i<s1.length(); i++){
    //System.out.println(i+" "+s1.charAt(i)+" "+s1.codePointAt(i));
}
  }
  }
}

