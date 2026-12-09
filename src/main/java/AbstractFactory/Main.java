package AbstractFactory;

public class Main {
    public static void main(String[] args) {

        ContactFactory spainFactory = new SpainContactFactory(
                "Carrer Elkano 69", "Barcelona", "08004", "674567890");

        Contact contactSpain = new Contact(spainFactory);
        System.out.println(contactSpain);

        ContactFactory usaFactory = new USAContactFactory(
                "1629 G Sweetwater rd", "National City", "CA 91950", "6199264566");
        Contact contactUSA = new Contact(usaFactory);
        System.out.println(contactUSA);
    }
}
