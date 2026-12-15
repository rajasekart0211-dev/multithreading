package com.learning.multiThreading;

public class ThreadSyncronisation {
    private static int counter = 0;

    public static void main(String[] args) {
        Thread one = new Thread(()->{
            for(int i=0; i<1000; i++)
                increment();
        });

        Thread two = new Thread(()->{
            for(int i=0; i<1000; i++)
                increment();
        });

        one.start();
        two.start();

        try {
            one.join();
            two.join();
        }catch (Exception e){

        }

        System.out.println("Counter :"+counter);

    }

    public static synchronized void increment(){
        counter++;
    }

}
