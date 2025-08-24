import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int ilk = 0, ikinci = 1;

        Scanner inp = new Scanner(System.in);
        System.out.print("Sayı örgüsü için bir sayı giriniz : ");
        int n = inp.nextInt();

        for (int i =0; i<=n; i++){
            int sonraki = ilk + ikinci;

            System.out.print( sonraki + "\t");

            ilk = ikinci;
            ikinci = sonraki;
        }
    }
}