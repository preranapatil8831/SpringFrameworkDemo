package org.example;

public class Student {
    private  int roll;
    private FullStack fullStack;
    public Student() {
        System.out.println("student constructor");
    }

    public Student(FullStack fullStack) {
        this.fullStack = fullStack;
    }
    //    public int getRoll() {
//        return roll;
//    }
//
//    public void setRoll(int roll) {
//        this.roll = roll;
//    }


    public FullStack getFullStack() {
        return fullStack;
    }

    public void setFullStack(FullStack fullStack) {
        this.fullStack = fullStack;
    }

    void study(){
        fullStack.learn();
    }
}


