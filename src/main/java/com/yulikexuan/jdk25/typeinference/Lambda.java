//: com.yulikexuan.jdk25.typeinference.Lambda.java

package com.yulikexuan.jdk25.typeinference;


import java.util.List;

import lombok.NonNull;


class Lambda {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3);

        numbers.forEach((Integer number) -> System.out.println(number * 2));
        numbers.forEach((number) -> System.out.println(number * 2));
        numbers.forEach(number -> System.out.println(number * 2));

        // numbers.forEach((@NonNull number) -> System.out.println(number * 2)); //ERROR

        numbers.forEach((@NonNull var number) -> System.out.println(number * 2));
    }

} /// :~