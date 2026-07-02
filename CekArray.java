/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum08062026;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class CekArray {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int[] angka = {10,20,30,40,50};
        try{
        System.out.print("Mau bagi angka iindex ke berapa = ");
        int index = input.nextInt();
        System.out.println("Angka pada index "+index+" adalah "+ angka[index]);
        
        System.out.print("Mau dibagi berapa = ");
        int pembagi = input.nextInt();
        
        int hasil = angka[index]/pembagi;
        System.out.print("hasil pembagian ="+hasil);
        }// 1.Exception Array diluar jangkauan
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Index array tidak ada, masukan 0-4");
        }// 2.Input Tidak Sesuai
        catch(InputMismatchException e){
            System.out.println("Pastikan input berupa angka");
        }// 3.Pembagian dengan nol
        catch(ArithmeticException e){
            System.out.println("Tidak boleh pembagian dengan 0");
        }// finally just option boleh ada, boleh tidak
        finally {
            System.out.println("Proses selesai, isi array adalah = ");
        }// tampilkan isi array
        
    }   
}
