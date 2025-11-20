//: com.yulikexuan.jdk25.typeinference.LocalVariable.java

package com.yulikexuan.jdk25.typeinference;


import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;

import java.util.List;
import java.util.Map;


class LocalVariable {

    static final List<String> LANGUAGES =
            List.of("C++", "C", "Erlang", "Elm", "Haskell", "Ruby", "Python");

    static final List<String> JVM_LANGUAGES =
            List.of("Java", "Kotlin", "Scala", "Groovy", "Clojure", "JRuby");

    static List<Map<Integer, List<String>>> namesByLength() {

        /*
        {
            List<String> languages =
                    List.of("C++", "C", "Erlang", "Elm", "Haskell", "Ruby", "Python");

            List<String> jvmLanguages =
                    List.of("Java", "Kotlin", "Scala", "Groovy", "Clojure", "JRuby");

            Map<Integer, List<String>> namesByLength = languages.stream()
                    .collect(groupingBy((String name) -> name.length(),
                            mapping((String name) -> name.toUpperCase(), toList())));

            Map<Integer, List<String>> jvmNamesByLength = jvmLanguages.stream()
                    .collect(groupingBy((String name) -> name.length(),
                            mapping((String name) -> name.toUpperCase(), toList())));
            System.out.println(namesByLength);
            System.out.println(jvmNamesByLength);
        }
        */

        var groupingCriteria = groupingBy(
                String::length, mapping((String n) -> n.toUpperCase(), toList()));

        return List.of(LANGUAGES.stream().collect(groupingCriteria),
                JVM_LANGUAGES.stream().collect(groupingCriteria));
    }

} /// :~