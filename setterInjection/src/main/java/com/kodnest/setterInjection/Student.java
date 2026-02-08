package com.kodnest.setterInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    Laptop ref;

    void study() {
        System.out.println("Student is studying");
    }

    void useLaptop() {
        ref.work();
    }

    //Setter and Getter Injection
    public Laptop getRef() {
        return ref;
    }

    @Autowired
    public void setRef(Laptop ref) {
        this.ref = ref;
    }
}
