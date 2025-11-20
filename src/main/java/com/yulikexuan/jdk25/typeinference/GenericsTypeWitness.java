//: com.yulikexuan.jdk25.typeinference.GenericsTypeWitness.java

package com.yulikexuan.jdk25.typeinference;


import java.util.function.Consumer;


class GenericsTypeWitness {

    public <T> void process(Consumer<T> consumer) {
    }

    public static void display(int value) {
    }

    public static void main(String[] args) {

        GenericsTypeWitness instance = new GenericsTypeWitness();

        // error: incompatible types: Object cannot be converted to int
        // instance.process(input -> display(input)); //ERROR

        instance.<Integer>process(input -> display(input));
    }

} /// :~