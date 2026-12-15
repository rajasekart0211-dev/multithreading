package com.learning.multiThreading;

public class DaemonThread {

    public static void main(String[] args) {
        Thread bgThread = new Thread(new DaemonHelper());
        Thread usThread = new Thread(new UserHelper());
        bgThread.setDaemon(true);

        bgThread.start();
        usThread.start();
    }
}

class DaemonHelper implements Runnable{

    @Override
    public void run() {
        int count = 0;

        while(count < 500){
            try {
                Thread.sleep(100);
            }catch (Exception e){

            }
            count++;
            System.out.println("Daemon helper running, count="+count);
        }

    }
}

class UserHelper implements Runnable{

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
        }catch (Exception e){

        }

        System.out.println("User thread done with execution!");
    }
}