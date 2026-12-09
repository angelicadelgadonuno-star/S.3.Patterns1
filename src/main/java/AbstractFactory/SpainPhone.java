package AbstractFactory;

public class SpainPhone implements Phone {
    private final String number;

    public SpainPhone(String number) {
        this.number = number.replaceAll("\\s+", "");
    }

    @Override
    public String format() {
        if(number.length() != 9){
            throw new IllegalArgumentException("Spanish phone numbers must have 9 digits, got: " + number);
        }
        return String.format("+ 34 %s %s %s %s",
                number.substring(0,3),
                number.substring(3,5),
                number.substring(5,7),
                number.substring(7,9));

    }
}
