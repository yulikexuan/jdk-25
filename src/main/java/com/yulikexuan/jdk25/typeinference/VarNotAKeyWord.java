//: com.yulikexuan.jdk25.typeinference.VarNotAKeyword.java

package com.yulikexuan.jdk25.typeinference;


import java.util.List;


class VarNotAKeyWord {

    static void main() {
        var var = "var";
        var list = List.of(0, 1.2, 3L);
        String val = switch (list) {
            case List<? extends Number> l2 -> "List<Number>";
        };
    }

    CharSequence attribute(String name) {
        return name;
    }

} /// :~