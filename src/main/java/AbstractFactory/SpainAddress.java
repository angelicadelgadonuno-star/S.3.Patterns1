package AbstractFactory;

public class SpainAddress implements Address{

    private final String street;
    private final String city;
    private final String postalCode;

    public SpainAddress(String street, String city, String postalCode) {
        this.street = street.trim();
        this.city = city.trim();
        this.postalCode = postalCode.trim();
    }

    @Override
    public String format() {
        return String.format("%s %s %s", street, city, postalCode);
    }
}
