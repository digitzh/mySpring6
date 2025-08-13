package com.digitzh.spring6.iocxml;

public class User implements UserI{
    private String name;
    private Integer age;

    @Override
    public void run(){
        System.out.println("run...");
    }
}
