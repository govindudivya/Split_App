public class User {
    private final String userId;
    private final String name;
    private final String mailId;

    public User(String userId, String name, String mailId) {
        this.userId = userId;
        this.name = name;
        this.mailId = mailId;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getMailId() {
        return mailId;
    }
}
