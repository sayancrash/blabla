import java.io.*;
import java.util.*;

public class Main {
    static void bubble(int[] a){
        int n = a.length;

        for(int i = 0; i < n - 1; i++){
            boolean ok = false;
            for(int j = 0; j < n - i - 1; j++){

                if(a[j] > a[j + 1]){
                    int cur = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = cur;
                    ok = true;
                }
            }
            if(!ok){
                break;
            }
        }
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        bubble(a);
        for(int v : a){
            System.out.print(v + " ");

        }
    }
}
