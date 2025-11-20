//: com.yulikexuan.jdk25.typeinference.VerifyBehaviorsTest.java

package com.yulikexuan.jdk25.typeinference;


import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collection;
import java.util.List;

import com.google.common.collect.Lists;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator.ReplaceUnderscores;
import org.junit.jupiter.api.Test;


@DisplayName("Test VerifyBehaviors Class - ")
@DisplayNameGeneration(ReplaceUnderscores.class)
class VerifyBehaviorsTest {

    private List<Integer> numbers = List.of(1, 2, 3);

    @Test
    void remove_From_Collection() {

        // Given
        Collection<Integer> numBag = Lists.newArrayList(numbers);

        // When
        numBag.remove(1);

        // Then
        assertThat(numBag).containsExactly(2, 3);
    }

    @Test
    void remove_From_List() {

        // Given
        List<Integer> numBag = Lists.newArrayList(numbers);

        // When
        numBag.remove(1);

        // Then
        assertThat(numBag).containsExactly(1, 3);
    }

}
