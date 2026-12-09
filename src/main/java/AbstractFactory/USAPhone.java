package AbstractFactory;

public class USAPhone implements Phone {
    private final String phoneNumber;

    public USAPhone(String phoneNumber) {
        this.phoneNumber = phoneNumber.replaceAll("\\D", "");
    }

    @Override
    public String format() {
        if (phoneNumber.length() != 10) {
            throw new IllegalArgumentException("USA phone numbers length should be at least 10 digits, got: " + phoneNumber);
        }
        return String.format("+1 (%s) %s-%s",
                phoneNumber.substring(0, 3),
                phoneNumber.substring(3, 6),
                phoneNumber.substring(6, 10));
    }
}
