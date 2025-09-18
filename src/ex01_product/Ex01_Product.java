/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex01_product;
import java.util.Scanner;
public class Ex01_Product {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap ma san pham: ");
        String id = scanner.nextLine();
        
        System.out.println("Nhap ten san pham:");
        String name = scanner.nextLine();
        
        System.out.println("Nhap gia goc:");
        double price = scanner.nextDouble();
        
        System.out.println("Nhap % giam gia:");
        double discount = scanner.nextDouble();
        
        Product src = new Product(id,name,price,discount);
        src.displayInfo();
        Product.storeInfo();
        scanner.close();

    }
    
}
