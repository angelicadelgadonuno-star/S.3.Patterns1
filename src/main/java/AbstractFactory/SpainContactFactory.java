package AbstractFactory;

public class SpainContactFactory implements ContactFactory {
    private final String street;
    private final String city;
    private final String zipCode;
    private final String phoneNumber;

    public SpainContactFactory(String street, String city, String zipCode, String phoneNumber) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public Phone createPhone() {
        return new SpainPhone(phoneNumber);
    }

    @Override
    public Address createAddress() {
        return new SpainAddress(street, city, zipCode);
    }
}
