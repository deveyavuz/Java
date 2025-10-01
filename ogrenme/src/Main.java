import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner secimx = new Scanner(System.in);
        Scanner secimy = new Scanner(System.in);
        Scanner secimz = new Scanner(System.in);
        int secim;
        int sayi1;
        int sayi2;
        System.out.println("=== Hesap Makinesi ===");
        System.out.println("1 - Toplama");
        System.out.println("2 - Çıkarma");
        System.out.println("3 - Çarpma");
        System.out.println("4 - Bölme");
        System.out.print("Seçiminiz: ");
        secim = secimx.nextInt();
        System.out.print("1. Sayıyı giriniz: ");
        sayi1 = secimy.nextInt();
        System.out.print("2. Sayıyı giriniz: ");
        sayi2 = secimz.nextInt();





        if(secim == 1){
            System.out.print(sayi1 + " ile " + sayi2 + " toplamı: "+(sayi1+sayi2));

        }
        else if(secim == 2){
            System.out.print(sayi1 + " ile " + sayi2 + " farkı: "+ (sayi1-sayi2));
        }
        else if(secim == 3){
            System.out.print(sayi1 + " ile " + sayi2 + " çarpımı: "+ (sayi1*sayi2));
        }
        else if(secim == 4){
            System.out.print(sayi1 + " ile " + sayi2 + " bölümü: "+ ((double)sayi1/sayi2));
        }

        }
    }
