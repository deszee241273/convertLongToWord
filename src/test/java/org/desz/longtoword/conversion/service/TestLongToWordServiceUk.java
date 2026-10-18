package org.desz.longtoword.conversion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.desz.longtoword.exceptions.ConversionException;
import org.desz.longtoword.language.ProvLang;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TestLongToWordServiceUk {
	private static final String MAX_INT = "two billion one hundred and forty seven million four hundred and eighty three thousand six hundred and forty seven";

	private LongToWordService longToWordService;

	@BeforeEach
	void init() {
		longToWordService = new LongToWordService();

	}

	@ParameterizedTest
	@MethodSource("assertions")
	@DisplayName("test conversion of long to English word.")
	void test(String exp, Long toConvert) throws ConversionException {

		assertEquals(exp, longToWordService.convert(toConvert, ProvLang.UK));
	}

	private static Stream<Arguments> assertions() {

		return Stream.of(
				Arguments.of("twelve million one hundred and twenty three thousand one hundred and thirteen",
						12123113L),
				Arguments.of("zero", 0L), Arguments.of("one", 1L), Arguments.of(MAX_INT, 2147483647L),
				Arguments.of("fifteen", 15L), Arguments.of("twenty three", 23L), Arguments.of("one hundred", 100L),
				Arguments.of("one million", 1000000L), Arguments.of("one hundred and one", 101L)

		);
	}

}
