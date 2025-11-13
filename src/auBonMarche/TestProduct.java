package auBonMarche;

import java.time.LocalDate;

public class TestProduct {

    public static void main(String[] args) {

        Product orange = new Product("orange", Unit.PIECE, 1.5, 12.0, LocalDate.parse("2025-10-15"));
        System.out.println(orange);
        System.out.println(orange.getShelfLifeDays());
    }

}
