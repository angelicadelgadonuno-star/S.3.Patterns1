package AbstractFactory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContactFactoryTest {

    @Test
    void spainAddressFormatsCorrectly() {
        ContactFactory factory = new SpainContactFactory(
                "Carrer Elkano 69", "Barcelona", "08004", "674567890");
        assertEquals("Carrer Elkano 69 Barcelona 08004",
                factory.createAddress().format());
    }

    @Test
    void spainPhoneFormatsCorrectly() {
        ContactFactory factory = new SpainContactFactory("Carrer de la Francia Xica 17", "Barcelona",
                "08004", "674567890");
        assertEquals("+34 674 56 78 90", factory.createPhone().format());
    }

    @Test
    void usaAddressFormatsCorrectly() {
        ContactFactory factory = new USAContactFactory("154 5th Avenue",
                "New York", "NY 10001", "0987654321");
        assertEquals("154 5th Avenue New York NY 10001", factory.createAddress().format());
    }

    @Test
    void usaPhoneFormatsCorrectly() {
        ContactFactory factory = new USAContactFactory("1629 G Sweetwater rd",
                "National City", "CA 91950", "6199264566");
        assertEquals("+1 (619) 926-4566", factory.createPhone().format());
    }

    @Test
    void contactSpainToStringIsComplete() {
        ContactFactory factory = new SpainContactFactory(
                "Carrer Major 34", "Barcelona", "08001", "623456789");
        Contact contact = new Contact(factory);
        assertEquals("Address: Carrer Major 34 Barcelona 08001 | Phone: +34 623 45 67 89",
                contact.toString());
    }

    @Test
    void contactUSAToStringIsComplete() {
        ContactFactory factory = new USAContactFactory(
                "154 5th Avenue", "New York", "NY 10001", "0987654321");
        Contact contact = new Contact(factory);
        assertEquals("Address: 154 5th Avenue New York NY 10001 | Phone: +1 (098) 765-4321",
                contact.toString());
    }

    @Test
    void spainPhoneRejectsInvalidLength() {
        ContactFactory factory = new SpainContactFactory(
                "Carrer Major 34", "Barcelona", "08001", "12345");
        assertThrows(IllegalArgumentException.class,
                () -> factory.createPhone().format());
    }

    @Test
    void usaPhoneRejectsInvalidLength() {
        ContactFactory factory = new USAContactFactory(
                "154 5th Avenue", "New York", "NY 10001", "123");
        assertThrows(IllegalArgumentException.class,
                () -> factory.createPhone().format());
    }
}
