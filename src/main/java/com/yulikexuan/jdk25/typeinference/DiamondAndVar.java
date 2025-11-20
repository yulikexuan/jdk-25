//: com.yulikexuan.jdk25.typeinference.DiamondAndVar.java

package com.yulikexuan.jdk25.typeinference;


import java.util.ArrayList;


class DiamondAndVar {

    static void declareVarWithDiamond() {
        var values = new ArrayList<>(); // Bad idea, please don't
        values.add(1);
        values.add("hi"); //Not an ERROR
    }

} /// :~