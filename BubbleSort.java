import java.util.Scanner;

public class BubbleSort {
    static int[] tab = new int[10];

    static void sortuj(){
        for (int i =0;i<tab.length;i++){
            for (int j =0;j<tab.length-1-i;j++){
                if(tab[j]<tab[j+1]){
                    int temp = tab[j];
                    tab[j] = tab[j+1];
                    tab[j+1]= temp;

                }
            }
        }
    }
    static void wyswietl(){
        for (int i =0;i<tab.length;i++){
            System.out.print(tab[i] + "");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        for (int i =0; i<tab.length;i++){
            System.out.print("Podaj liczbę " + (i+1) + ": ");
            tab[i] = sc.nextInt();
        }
        sortuj();
        wyswietl();
    }
}
