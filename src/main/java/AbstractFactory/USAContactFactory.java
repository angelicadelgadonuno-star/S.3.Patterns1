package AbstractFactory;

public class USAContactFactory  implements ContactFactory{

    private final String street;
    private final String city;
    private final String stateAndZipCode;
    private final String phoneNumber;

    public USAContactFactory(String street, String city, String stateAndZipCode, String phoneNumber) {
        this.street = street;
        this.city = city;
        this.stateAndZipCode = stateAndZipCode;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public Phone createPhone() {
        return new USAPhone(phoneNumber);
    }

    @Override
    public Address createAddress() {
        return new USAAddress(street, city, stateAndZipCode);
    }
}
