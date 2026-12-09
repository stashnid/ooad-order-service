package ua.edu.ucu.apps.orders.mail;

/** A gift letter: chocolates for clients under 18, wine for everyone else. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < ADULT_AGE ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client)
                + "\n\nWe have prepared a small gift for you with your next order: " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
