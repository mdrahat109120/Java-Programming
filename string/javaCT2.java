import java.util.Scanner;
public class javaCT2
{
  public static void main(String[]args)
  {
    Scanner sc = new Scanner(System.in);
  System.out.print("enter two number:");
  int num1 = sc.nextInt();
  int num2 = sc.nextInt();
  int sum = num1+num2;
  int subtra = num1-num2;
  int multi = num1*num2;
  double div = (double)num1/num2;
  int mod = num1%num2;
  System.out.println(sum+"addition"+subtra+"subtrction"+multi+"multi"+div+"division"+mod+"modulas");
}
}
  