package in.ankit;

public interface CompanyInterface {
       public void addSubscriber(CustomerInterface c);
       public void removeSubscriber(CustomerInterface c);
       public void notifyCustomer(String message);
}
