package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class EmailAlertObserverImpl implements NotificationAlertObserver{

    String emailId;
    StockObservable observable;

    //constructor injection
    public EmailAlertObserverImpl(String emailId, StockObservable observable){
        this.observable = observable;
        this.emailId = emailId;
    }
    @Override
    public void update() {
        sendMail(emailId, "product is availabe in stock hurry up!");
    }

    private void sendMail(String emailId, String msg){
        System.out.println("mail sent to :" + emailId);
    }
}
