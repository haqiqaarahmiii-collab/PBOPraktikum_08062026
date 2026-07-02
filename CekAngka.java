/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum08062026;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * 
 */
public class CekAngka {
    public static void main(String[] args) {
        int a,b;
        Scanner input = new Scanner(System.in);
        try{
        System.out.print("Masukan pembilang =");
        a = input.nextInt();
        System.out.print("Masukan penyebut =");
        b = input.nextInt();
        int hasil =a/b;
        System.out.println("hasil pembagian = "+hasil);
        }
        catch(InputMismatchException e){
            System.out.println("Harus input angka");
        }
        catch (ArithmeticException e){
            System.out.println("tidak boleh ada pembagian dengan 0");
        } finally{
            System.out.println("Pengecekan angka sukses");
        }
        
    }
    
}
