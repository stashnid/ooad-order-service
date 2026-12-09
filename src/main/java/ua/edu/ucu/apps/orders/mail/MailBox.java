package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.Iterator;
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
        if (info == null) {
            throw new IllegalArgumentException("info must not be null");
        }
        pending.add(info);
    }

    public int size() {
        return pending.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        int sent = 0;
        Iterator<MailInfo> it = pending.iterator();
        while (it.hasNext()) {
            sender.send(templates.create(it.next()));
            // A letter leaves the box only after it was sent, so a failure never loses or repeats letters.
            it.remove();
            sent++;
        }
        return sent;
    }
}
