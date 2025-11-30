package exercice2.tp8;

public interface INotification {
	void send(String recipient, String message);
    int getPriority();
    String getType();
    
}
