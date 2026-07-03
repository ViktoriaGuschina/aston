package lesson3;

public class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String countryOfOrigin;
    private int price;
    private boolean customerReservationStatus;

    public Product(String name, String productionDate, String manufacturer,
                   String countryOfOrigin, int price, boolean customerReservationStatus) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.customerReservationStatus = customerReservationStatus;
    }

    @Override
    public String toString() {
        return "Название товара: " + name + "\n" +
                "Дата производства: " + productionDate + "\n" +
                "Производитель: " + manufacturer + "\n" +
                "Страна происхождения: " + countryOfOrigin + "\n" +
                "Цена: " + price + " руб.\n" +
                "Состояние бронирования: " + customerReservationStatus;
    }

    public static Product withdrawalOfProducts() {
        return new Product("Ноутбук", "2023", "Apple", "США", 150000, true);
    }

    //задание 2
    public static Product[] buildProducts() {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Samsung S26 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5600, false);
        productsArray[2] = new Product("Samsung S27 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5601, true);
        productsArray[3] = new Product("Samsung S28 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5602, false);
        productsArray[4] = new Product("Samsung S29 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5603, true);
        return productsArray;
    }
}

