/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Keyaan
 */
public class ProductSalesReportMain {

    public static void main(String[] args) {

        int[][] salesData = {
            {300, 150, 700}, // YEAR 1
            {250, 200, 600} // YEAR 2
        };

        IProduct report = new ProductSales();

        System.out.println("PRODUCT SALES REPORT – 2025");
        System.out.println("--------------------------------------------");
        System.out.println("Total sales: " + report.TotalSales(salesData));
        System.out.println("Average sales: " + report.AverageSales(salesData));
        System.out.println("Maximum sales: " + report.MaxSale(salesData));
        System.out.println("Minimum sales: " + report.MinSale(salesData));
    }
}

