import java.util.Scanner;
class fName{
  public static void main(String[] args){
     
  Scanner input = new Scanner(System.in);
  String fName = input.nextLine();
  String sName = input.nextLine();

  int times = input.nextInt();

  for(int i = 1; i<=times; i++){

    System.out.println(fName + sName);
  }

  }
}