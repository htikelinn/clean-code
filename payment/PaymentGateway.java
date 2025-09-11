package payment;

public class PaymentGateway {
    // public void paymentProcess(String paymentMethod){
    //     if (paymentMethod.equals("creditCard")) {
            
    //     } else if (paymentMethod.equals("paypal")){

    //     } else {

    //     }
        
    // }

    private PaymentProcess paymentProcess;

    public PaymentGateway(PaymentProcess paymentProcess){
        this.paymentProcess = paymentProcess;
    }

    public void processPayment(){
        paymentProcess.paymentProcess();
    }

}
