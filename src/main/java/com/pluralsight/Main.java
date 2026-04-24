package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static String PRODUCTS_FILE_NAME = "src/main/resources/Products.csv";
    public static String mainMenu = """
                    Welcome to Thapa's Store!
            ----------------------------------
                        Main Menu
                    1. Display Products
                    2. Display Cart
                    3. Exit -closes out the application (X)
            
                    Select one of the options above:""";

    public static void main(String[] args) {

    }

    public static void setMainMenu(String mainMenu) {
        Main.mainMenu = mainMenu;
    }

    public static displayProducts() {
        for (Product p :  ) {
            p.displayAllProducts();
        }
    }
}