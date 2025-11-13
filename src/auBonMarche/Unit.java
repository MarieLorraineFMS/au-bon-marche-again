package auBonMarche;

public enum Unit {

    // Possible units
    KILOGRAM("kg"),
    PIECE("pièce");

    private final String label;

    Unit(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}