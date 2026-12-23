package com.gyan.threading;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class ProducerConsumerProblem {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(1);

        Runnable producer = ()->{
            int count=1;
           while (true){

               synchronized (list){

                   if(list.size() == 1) {
                       try {
                          // System.out.println("Producer is in waiting state");
                           list.wait();
                       } catch (InterruptedException e) {
                           e.printStackTrace();
                       }
                   }
                   try {
                       Thread.sleep(1000);
                   } catch (InterruptedException e) {
                       e.printStackTrace();
                   }
                   System.out.println("producer thread adding element to list "+count);
                   list.add(count);
                   count++;
                   list.notify();
               }
           }
        };

        Runnable consumer = ()->{
            while (true){
                synchronized (list){
                    if(list.size()==0) {
                        try {
                         //   System.out.println("consumer thread is waiting");
                            list.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println("Consumer threading data from list "+list.remove(0));
                    list.notify();

                }
            }
        };

        new Thread(producer).start();
        new Thread(consumer).start();
    }
}
