//: com.yulikexuan.jdk25.typeinference.LocalVariableTest.java

package com.yulikexuan.jdk25.typeinference;


import static com.yulikexuan.jdk25.typeinference.LocalVariable.namesByLength;
import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator.ReplaceUnderscores;
import org.junit.jupiter.api.Test;


@DisplayName("Test Type Inference with Local Variables - ")
@DisplayNameGeneration(ReplaceUnderscores.class)
class LocalVariableTest {

    @Test
    void able_To_Remove_Duplications() {

        // Given

        // When
        List<Map<Integer, List<String>>> languages =namesByLength();

        // Then
        assertAll(() -> {
            assertThat(languages.getFirst()).containsExactly(
                    entry(1, List.of("C")),
                    entry(3, List.of("C++", "ELM")),
                    entry(4, List.of("RUBY")),
                    entry(6, List.of("ERLANG", "PYTHON")),
                    entry(7, List.of("HASKELL")));
            assertThat(languages.getLast()).containsExactly(
                    entry(4, List.of("JAVA")),
                    entry(5, List.of("SCALA", "JRUBY")),
                    entry(6, List.of("KOTLIN", "GROOVY")),
                    entry(7, List.of("CLOJURE")));
        });

    }

}
