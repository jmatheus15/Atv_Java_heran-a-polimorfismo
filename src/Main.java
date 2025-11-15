import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> produtos = new ArrayList<>();

        System.out.print("Enter the number of Producs: ");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++) {


            System.out.println("Product #"+i+":");

            System.out.print("Common, used or imported (c/u/i)? ");

            char tipo =  sc.next().charAt(0);

            System.out.print("Name: ");
            String name = sc.next();

            sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            sc.nextLine();

            if (tipo == 'c') {
                produtos.add(new Product(name, price));
            }


            else if(tipo=='i'){
                System.out.println("Custom fee: ");
                Double customFee = sc.nextDouble();
                produtos.add(new ImportedProduct(name, price, customFee));

            } else  {
                System.out.print("Data de fabricacao (DD/MM/YYYY): ");
                LocalDate date = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                produtos.add(new UsedProduct(name, price, date));

            }

        }

        System.out.println("Price Tags: ");

        for (Product a : produtos) {
            System.out.println(a.priceTag());

        }



    }
}