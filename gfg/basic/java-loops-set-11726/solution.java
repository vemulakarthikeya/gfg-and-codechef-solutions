import java.util.Scanner;

class GFG {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    // code here
    int count = 0;
    for (int i = 1; i <= n; i++) {
        System.out.print(count+=2);
        if(i < n){
            System.out.print(" ");
        }
    }
    sc.close();
  }
}