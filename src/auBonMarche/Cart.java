package auBonMarche;

public class Cart {
    private Product product;
    private int quantity;

    ///////////////// CONSTRUCTOR /////////////////////////////

    public Cart(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    //////////////// GETTERS /////////////////////////////////

    public Product getProduct() {
        return this.product;
    }

    public int getQuantity() {
        return this.quantity;
    }

    //////////////// SETTERS /////////////////////////////////

    public void setProduct(Product product) {
        if (product != null) {
            this.product = product;
        }
    }

    public void setQuantity(int quantity) {
        // Prevent negative & apply a minimal default
        if (quantity < 0) {
            System.out.println("La quantité ne peut pas être inférieure à 0.");
            this.quantity = 0;
        } else {
            this.quantity = quantity;
        }
    }

    @Override
    public String toString() {
        return "Article : " + product.getName();
    }
}
