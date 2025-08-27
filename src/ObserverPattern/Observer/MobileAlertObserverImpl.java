package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class MobileAlertObserverImpl implements NotificationAlertObserver{

    String mobNumber;
    StockObservable observable;
    //constructor injection
    public MobileAlertObserverImpl(String emailId, StockObservable observable){
        this.observable = observable;
        this.mobNumber = emailId;
    }
    @Override
    public void update() {
        sendMsgOnMobile(mobNumber, "product is availabe in the stock hurry up!");
    }

    private void sendMsgOnMobile(String mobNumber, String msg){
        System.out.println("msg sent to : " + mobNumber);
    }
}
