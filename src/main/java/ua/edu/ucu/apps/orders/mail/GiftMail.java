package ua.edu.ucu.apps.orders.mail;

/** Gift letter: chocolates for clients under 18, wine otherwise. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client)
                + "\nWe have a gift for you: " + gift + " with your next order!";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
