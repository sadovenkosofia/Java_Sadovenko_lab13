package ua.edu.ucu.apps.orders.mail;

/** Birthday letter. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\nHappy birthday! Our flower shop wishes you a wonderful day.";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
