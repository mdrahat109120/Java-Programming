public class Tester2 {

    public static void main(String[] args) {
        Cat2 c1 = new Cat2();
        c1.color = "white";
        Cat2 c2 = new Cat2();
        c2.color = "purple";
        System.out.println("c1======");
        c1.details();
        System.out.println("c2======");
        c2.details();
        c1.changeAction("jumping");
         System.out.println("c1======");
        c1.details();
    }
}
        
