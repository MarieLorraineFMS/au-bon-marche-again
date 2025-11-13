package auBonMarche;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Product {

    private String name;
    private Unit unit;
    private double price;
    private double stock;
    private LocalDate pickingDate;
    private long shelfLifeDays;

    ////////////////// CONSTRUCTOR ////////////////////////////////////////////////

    public Product(String name, Unit unit, double price, double stock, LocalDate pickingDate) {
        this.name = name;
        this.unit = unit;
        this.price = price;
        this.stock = stock;
        this.pickingDate = pickingDate;
        this.shelfLifeDays = calculateShelfLifeDays();
    }

    ////////////////// GETTERS ////////////////////////////////////////////////

    public String getName() {
        return name;
    }

    public Unit getUnit() {
        return unit;
    }

    public double getPrice() {
        return price;
    }

    public double getStock() {
        return stock;
    }

    public LocalDate getPickingDate() {
        return pickingDate;
    }

    public long getShelfLifeDays() {
        return shelfLifeDays;
    }

    ////////////////// SETTERS ////////////////////////////////////////////////

    public void setStock(double stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Article : " + name + ". Prix : " + price + "euros/" + unit.getLabel() + " En stock : " + stock
                + " " + unit.getLabel()
                + " Date de récolte : " + pickingDate.toString() + " Date d'expiration : " + calculateExpirationDate();
    }

    long calculateShelfLifeDays() {

        LocalDate now = LocalDate.now();

        long diff = ChronoUnit.DAYS.between(pickingDate, now);

        System.out.println("Différence en jours : " + diff);

        return diff;

    }

    public LocalDate calculateExpirationDate() {
        LocalDate expirationDate = pickingDate.plusDays(shelfLifeDays);
        System.out.println("Date d'expiration : " + expirationDate);

        return expirationDate;
    }

}
