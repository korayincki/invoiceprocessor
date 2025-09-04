package com.workshop.invoice;

public class PromotionEngine {
    public double promo(int type, double amount){
        if(type==2){ return 0.07; }
        if(type==3){ double d=0.15; if(amount>1000){ d+=0.05;} return d; }
        if(type==4){ double d=0.10; if(amount>800){ d+=0.02;} return d; }
        if(amount>500){ return 0.03; }
        return 0.0;
    }
}
