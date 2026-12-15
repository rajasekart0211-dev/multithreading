package com.learning.multiThreading;

public class JoinThreadExample {
    public static void main(String[] args) {
        Thread one = new Thread(()->{
            for (int i=0; i<10; i++)
                System.out.println("from one: "+i);
        });

        Thread two = new Thread(()->{
            for (int i=0; i<10; i++)
                System.out.println("from two: "+i);
        });

        one.start();
        two.start();

        try {
            one.join();
            two.join();
        }catch (Exception e){

        }

        System.out.println("Done executing the threads");

    }
}
