package lesson_4.homework.level_4_junior;

public class StockDemo {

    static void main() {
        Stock stock = new Stock(10, "Amazon");

        System.out.println("Company = " + stock.getCompanyName());
        System.out.println("Current Price = " + stock.getCurrentPrice());
        System.out.println("Min Price = " + stock.getMinPrice());
        System.out.println("Max Price = " + stock.getMaxPrice());

        stock.updatePrice(15);
        stock.updatePrice(7);
        stock.updatePrice(14);

        System.out.println("Company = " + stock.getCompanyName());
        System.out.println("Current Price = " + stock.getCurrentPrice());
        System.out.println("Min Price = " + stock.getMinPrice());
        System.out.println("Max Price = " + stock.getMaxPrice());
    }
}
