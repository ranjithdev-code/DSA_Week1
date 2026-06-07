import java.util.Scanner;
class Triangle{
  public static void main(String[] args)
  {
    Scanner input = new Scanner(System.in);
    int a = input.nextInt();
    int b = input.nextInt();  
    int c = input.nextInt();
    int D = a+b+c;
    if(D==180){
      System.out.println("Triangle Can be formed");
    } else {
      System.out.println("Triangle Cannot be formed");
    }
  }
}