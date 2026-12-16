package aquarium;

/* This class is for aquarim customers */
public class Customer extends Person {

    private static int countCustomer = 0;

    private String subscriptionType;
    private boolean banned;

    public Customer(String name, String email, String password) {
        super(name, email, password);
        countCustomer++;
        subscriptionType = "None";
        banned = false;
    }

    public static int getCountCustomer() {
        return countCustomer;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }

    public void setSubscriptionType(String type) {
        if (type != null) {
            subscriptionType = type;
        }
    }

    public boolean isBanned() {
        return banned;
    }

    public void setBanned(boolean ban) {
        banned = ban;
    }

    public String toString() {
        String result = super.toString();
        result +=  ", subscriptionType=" + subscriptionType;
        result +=  ", banned=" + banned;
        result += "/n";
        return result;
    }
}