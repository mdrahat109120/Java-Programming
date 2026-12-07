public class Tester
{ 
  public static void main(String[]args)
  {
    //classname variable = new classname()
    Student s1 = new Student(); //object/instance1
      Student s2 = new Student(); //object/instance2
      s1.name = "Bob";
        s1.id = "11";
        s2.name = "carol";
        s2.id = "33";
      System.out.println(s1.name);
    System.out.println(s1.id);
    System.out.println(s2.name);
    System.out.println(s2.id);
    
   
  }
}