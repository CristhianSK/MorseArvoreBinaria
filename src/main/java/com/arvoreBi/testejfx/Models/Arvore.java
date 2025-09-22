package com.arvoreBi.testejfx.Models;
import com.arvoreBi.testejfx.Models.MyNode;

public class Arvore {
    private MyNode root;

    public Arvore(){
        this.root = null;
    }

    public void inserir (char texto){
        MyNode node = new MyNode(texto);
        inserirP(node, null);


    }

    private void inserirP(MyNode node, MyNode pai){
        MyNode temp;

        if (root == null){
            root = node;
            return;
        }

        if (node.element == '.'){
            if (pai.left == null){
                pai.left = node;
            }else{
                inserirP(node, pai.left);
            }
        }

        if (node.element == '-'){
            if (pai.right == null){
                pai.right = node;
            }else{
                inserirP(node, pai.right);
            }
        }

        if (pai.right == null && node.element == '-'){
            pai.right = node;
        }else if (pai.left == null && node.element == '.'){
            pai.left = node;
        }else{
            inserirP(node, pai);
        }



    }
}
