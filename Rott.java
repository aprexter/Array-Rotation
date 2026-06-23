package Rotation;

import java.util.Arrays;
import java.util.Scanner;

public class Rott {
    public static void justRev(){
        int a[]= {1,2,3,4,5};
        int temp=0;
        for(int i=0;i<a.length-1;i++){
            for(int j=0;j<a.length-i-1;j++){
                temp=a[j];
                a[j]=a[j+1];
                a[j+1]=temp;
            }
        }
        System.out.println(Arrays.toString(a));
        for(int i=0;i<a.length-1;i++){
            for(int j=a.length-1;j>i;j--){
                temp=a[j];
                a[j]=a[j-1];
                a[j-1]=temp;
            }
        }
        System.out.println(Arrays.toString(a));



    }
    public static void SecMeth(){
        int a[]= {1,2,3,4,5};
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        int s=0,e=a.length-1, temp=0;
        while(s<e){
            temp=a[s];
            a[s]=a[e];
            a[e]=temp;
            s++;
            e--;
        }
        System.out.println(Arrays.toString(a));

        s=0;
        e=q%a.length-1;
       while (s<e){
           temp=a[s];
           a[s]=a[e];
           a[e]=temp;
           s++;
           e--;
       }
        s=q%a.length;
        e=a.length-1;
        while (s<e){
            temp=a[s];
            a[s]=a[e];
            a[e]=temp;
            s++;
            e--;
        }


        System.out.println(Arrays.toString(a));
    }


    public static void main(String[] args) {
        //First Method which is by moving one by one
        /*int a[]= {1,2,3,4,5};
        Scanner sc=new Scanner(System.in);
        int q=sc.nextInt();
        for(int j=1;j<=q%5;j++){
            int temp=a[a.length-1];
            for(int i=a.length-1; i>0;i--){
                a[i]=a[i-1];
            }
            a[0]=temp;
        }

        System.out.println(Arrays.toString(a));*/
        //SecMeth();
        justRev();
    }
}
