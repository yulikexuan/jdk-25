//: com.yulikexuan.jdk25.typeinference.GenericsTypeInferenceTest.java

package com.yulikexuan.jdk25.typeinference;


import static com.yulikexuan.jdk25.typeinference.GenericsTypeInference.singletonList;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.util.List;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator.ReplaceUnderscores;
import org.junit.jupiter.api.Test;


@DisplayName("Test Generics Type Inference - ")
@DisplayNameGeneration(ReplaceUnderscores.class)
class GenericsTypeInferenceTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    void singleton_List_Is_Immutable() {

        // Given
        String justOne = RandomStringUtils.insecure().randomAlphabetic(10);

        // When
        List<String> singletonNameList = singletonList(justOne);

        // Then
        assertAll(() -> {
            assertThat(singletonNameList).hasSize(1).containsExactly(justOne);
            assertThatThrownBy(() -> singletonNameList.clear())
                    .isExactlyInstanceOf(UnsupportedOperationException.class);
            assertThatThrownBy(() -> singletonNameList.add("another"))
                    .isExactlyInstanceOf(UnsupportedOperationException.class);
        });

    }

    @Test
    void empty_Lists_Are_Immutable() {

        // Given
        List<String> emptyNameList = GenericsTypeInference.emptyList();
        List<Integer> emptyIntegerList = GenericsTypeInference.emptyList2();

        // When
        // Then
        assertAll(() -> {
            assertThat(emptyNameList).isEmpty();
            assertThat(emptyIntegerList).isEmpty();
            assertThatThrownBy(() -> emptyNameList.add("another"))
                    .isExactlyInstanceOf(UnsupportedOperationException.class);
            assertThatThrownBy(() -> emptyIntegerList.add(Integer.valueOf(10)))
                    .isExactlyInstanceOf(UnsupportedOperationException.class);
        });

        emptyNameList.clear();
    }
}
