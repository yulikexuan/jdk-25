//: com.yulikexuan.jdk25.typeinference.LambdaTypeInferenceFail.java

package com.yulikexuan.jdk25.typeinference;


import static java.util.Comparator.comparing;

import java.util.List;


class LambdaTypeInferenceFail {

    public static void main(String[] args) {

        List<String> languages = List.of(
                "Java", "Kotlin", "Scala", "Groovy", "Clojure", "JRuby");

        languages.stream()
                .sorted(comparing(name -> name.length()))
                .forEach(System.out::println);

//        languages.stream()
//                .sorted(comparing(name -> name.length()).reversed())
//                //ERROR:  cannot find symbol length() on variable name of type Object
//                .forEach(System.out::println);

        languages.stream()
                .sorted(comparing((String name) -> name.length()).reversed())
                .forEach(System.out::println);

        languages.stream()
                .sorted(comparing(String::length).reversed())
                .forEach(System.out::println);

    }

} /// :~