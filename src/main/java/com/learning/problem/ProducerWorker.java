package com.learning.problem;

import java.util.ArrayList;
import java.util.List;

public class ProducerWorker {

    public static void main(String[] args) {
        Worker worker = new Worker(5, 0);

        Thread one = new Thread(()->{
            try {
                worker.produce();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread two = new Thread(()->{
            try {
                worker.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        one.start();
        two.start();

    }

}

class Worker{
    private static Integer load = 0;
    private final Integer TOP;
    private final Integer BOTTOM;
    private final List<Integer> sequence;
    private final Object lock = new Object();

    Worker(Integer top, Integer bottom) {
        TOP = top;
        BOTTOM = bottom;
        this.sequence = new ArrayList<>();
    }

    public void produce() throws InterruptedException {
        synchronized (lock){
            while (true){
                if(load == TOP){
                    System.out.println("Sequence full, Waiting to be taken");
                    lock.wait();
                }else{
                    System.out.println(load + " Added to sequence");
                    sequence.add(load++);
                    lock.notify();
                }
                Thread.sleep(600);
            }
        }
    }

    public void consume() throws InterruptedException {
        synchronized (lock){
            while (true){
                if(load == BOTTOM){
                    System.out.println("Sequence empty, Waiting to be loaded");
                    lock.wait();
                }else{
                    System.out.println(load + " Taken from sequence");
                    sequence.removeFirst();
                    load--;
                    lock.notify();
                }
                Thread.sleep(600);
            }
        }
    }

}
