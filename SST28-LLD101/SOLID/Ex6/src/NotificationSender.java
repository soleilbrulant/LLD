public abstract class NotificationSender {

    protected final AuditLog audit;

    protected NotificationSender(AuditLog audit) {
        this.audit = audit;
    }

    public final void send(Notification n) {

        if (n == null)
            throw new IllegalArgumentException("notification cannot be null");

        if (n.body == null)
            throw new IllegalArgumentException("body cannot be null");

        validateChannel(n);
        doSend(n);
        auditSuccess();
    }

    protected void validateChannel(Notification n) {
        // default: no extra validation
    }

    protected abstract void doSend(Notification n);

    protected abstract void auditSuccess();
}