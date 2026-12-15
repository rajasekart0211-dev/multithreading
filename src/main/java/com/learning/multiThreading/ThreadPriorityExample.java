package com.learning.multiThreading;

public class ThreadPriorityExample {

    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName() + "says hi!");

        Thread one = new Thread(()->{
            System.out.println("Thread one says hi  as well!");
        });

        one.setPriority(Thread.MAX_PRIORITY);
        one.start();

    }

}
