//: com.yulikexuan.jdk25.typeinference.GenericsTypeInference.java

package com.yulikexuan.jdk25.typeinference;


import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.NullMarked;


@NullMarked
class GenericsTypeInference {

    static <T> List<T> singletonList(T object) {
        return Collections.singletonList(object);
    }

    static <T> List<T> emptyList() {
        return Collections.emptyList();
    }

    static <T> List<T> emptyList2() {
        return Collections.<T> emptyList();
    }

} /// :~