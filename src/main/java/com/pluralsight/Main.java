package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static String PRODUCTS_FILE_NAME = "src/main/resources/Products.csv";
    static Scanner scanner = new Scanner(System.in);

    public static String mainMenu = """
                          Welcome to Thapa's Store!
            -------------------------------------------------------
                        Main Menu
                    1. Display Products
                    2. Display Cart
                    3. Exit -Closes out the application (X)
            
                    Select one of the options above:""";

    public static void main(String[] args) {
        setMainMenu();
    }

    public static void setMainMenu() {
        System.out.println(mainMenu);

    }
// TODO: i gotta do this display product method
//    public static displayProducts() {
//        for (Product p :  ) {
//            p.displayAllProducts();
//        }
    }
