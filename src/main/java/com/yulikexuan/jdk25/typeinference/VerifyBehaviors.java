//: com.yulikexuan.jdk25.typeinference.VerifyBehaviors.java

package com.yulikexuan.jdk25.typeinference;


import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.NullMarked;


@NullMarked
class VerifyBehaviors {

    static void removeFromCollection(
            Collection<Integer> numbers, int numberToRemove) {

        numbers.remove(numberToRemove);
    }

    static void removeFromList(List<Integer> numbers, int numberToRemove) {
        numbers.remove(numberToRemove);
    }

} /// :~