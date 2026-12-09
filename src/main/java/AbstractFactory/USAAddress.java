package AbstractFactory;

public class USAAddress implements Address {
    private String street;
    private String city;
    private String stateAndZipCode;

    public USAAddress(String street, String city, String stateAndZipCode) {
        this.street = street.trim();
        this.city = city.trim();
        this.stateAndZipCode = stateAndZipCode.trim();
    }

    @Override
    public String format() {
        return String.format("%s %s %s", street, city, stateAndZipCode);
    }
}
