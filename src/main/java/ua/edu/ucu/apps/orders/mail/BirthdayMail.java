package ua.edu.ucu.apps.orders.mail;

/** A birthday letter: the greeting depends on the client's age and sex. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday! Our flower shop wishes you a day full of flowers and good moments.";
        return new Mail(client.getEmail(), "Happy birthday from the flower shop", body);
    }
}
