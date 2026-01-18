/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package customerservingthread;

/**
 *
 * @author Incredible
 */
public class CustomerServingThread {

    private static boolean ordercomplete=false;
    private static boolean orderpayed=false;
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Runnable myRunnable=new CustomorOrderingThread();
        
        Thread CustomerOrder=new Thread(myRunnable);
        Thread CustomerPay=new CustomerPaymentThread();
        Thread CustomerDel=new CustomerDeliveredThread();
        
        
        CustomerOrder.setPriority(Thread.MAX_PRIORITY);
        CustomerPay.setPriority(Thread.NORM_PRIORITY);
        CustomerDel.setPriority(Thread.MIN_PRIORITY);
        
       
        
        CustomerOrder.start();
        CustomerPay.start();
        CustomerDel.start();
    }
    
    static class  CustomorOrderingThread implements Runnable{
        
        @Override
        public void run(){
            
            synchronized (CustomerServingThread.class) {
                System.out.println("Customer serving has started");
                
                for (int i = 1; i < 4; i++) {
                    try{
                        Thread.sleep(1000);
                        
                        System.out.println("customer "+i+" has ordered");
                    }
                    catch(InterruptedException e){
                        System.out.println("1 interrupted");
                    }
                }
                ordercomplete=true;
                CustomerServingThread.class.notifyAll();
                
            }
        }
    }
    
    static class  CustomerPaymentThread extends Thread{
        
        @Override
        public void run(){
            
            synchronized (CustomerServingThread.class) {
                System.out.println("Customer payment has started");
                for (int i = 1; i < 4; i++) {
                    try{
                         while(!ordercomplete){
                     CustomerServingThread.class.wait();
                }
                   
                
                        Thread.sleep(1000);
                        
                        System.out.println("customer "+i+" has payed their amount");
                    }
                    catch(InterruptedException e){
                        System.out.println("2 interrupted");
                    }
                }
                orderpayed=true;
                CustomerServingThread.class.notifyAll(); 
            }
        }
    }
    
    static class  CustomerDeliveredThread extends Thread{
        
        @Override
        public void run(){
            
            synchronized (CustomerServingThread.class) {
              
               
                    try{
                         while(!orderpayed){
                     CustomerServingThread.class.wait();
                }
                          System.out.println("Customer order  delivering  has started");
                     for (int i = 1; i < 4; i++) {
                
                        Thread.sleep(1000);
                        
                        System.out.println("customer "+i+"'s order has been delivered");
                    }
                    }
                    catch(InterruptedException e){
                        System.out.println("2 interrupted");
                    }
                
              
                System.out.println("Processes have been completed");
            }
        }
    }
    
}
