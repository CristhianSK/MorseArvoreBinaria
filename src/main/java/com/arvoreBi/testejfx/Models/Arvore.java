package com.arvoreBi.testejfx.Models;
import com.arvoreBi.testejfx.Models.MyNode;

public class Arvore {
    private MyNode root;

    public Arvore(){
        this.root = null;
    }

    public void inserir (char texto){
        MyNode node = new MyNode(texto);
        inserirP(node, root);
    }

    private void inserirP(MyNode node, MyNode pai){
        if (root == null){
            root = node;
            return;
        }

        if (node.element == '.'){
            if (pai.left == null){
                pai.left = node;
                return;
            }else{
                inserirP(node, pai.left);
            }
        }

        if (node.element == '-'){
            if (pai.right == null){
                pai.right = node;
                return;
            }else{
                inserirP(node, pai.right);
            }
        }
    }

}
