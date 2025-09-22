package com.arvoreBi.testejfx.Models;

public class MyNode {
    char element;
    MyNode right;
    MyNode left;

    public MyNode(){
        this.element = ' ';
        this.right = null;
        this.left = null;
    }

    public MyNode(char element){
        this.element = element;
        this.right = null;
        this.left = null;
    }
}
