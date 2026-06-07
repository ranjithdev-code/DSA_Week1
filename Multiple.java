import java.util.Scanner;

class Multiple{
  public static void main(String[] args){
  Scanner input = new Scanner(System.in);
  int Num = input.nextInt();
  for(int i=1; Num*i<=1000; i++){
    int C = Num * i;
    System.out.println(C);
  }
}
}
