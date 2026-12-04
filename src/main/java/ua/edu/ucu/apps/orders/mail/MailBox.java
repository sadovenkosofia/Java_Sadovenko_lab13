package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> pending = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        pending.add(info);
    }

    public int size() {
        return pending.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        List<MailInfo> batch = List.copyOf(pending);
        pending.clear();
        for (MailInfo info : batch) {
            sender.send(templates.create(info));
        }
        return batch.size();
    }
}
