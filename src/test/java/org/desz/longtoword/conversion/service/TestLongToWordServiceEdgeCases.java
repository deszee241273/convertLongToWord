package org.desz.longtoword.conversion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.desz.longtoword.exceptions.ConversionException;
import org.desz.longtoword.language.ProvLang;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestLongToWordServiceEdgeCases {

    private LongToWordService service;

    @BeforeEach
    void setUp() {
        service = new LongToWordService();
    }

    @Test
    void rejectsNullLanguage() {
        assertThrows(NullPointerException.class, () -> service.convert(1L, null));
    }

    @Test
    void rejectsNegativeValuesAsConversionErrors() {
        assertThrows(ConversionException.class, () -> service.convert(-1L, ProvLang.UK));
    }

    @Test
    void handlesRepeatedCallsWithoutStateLeakage() throws ConversionException {
        assertEquals("nineteen", service.convert(19L, ProvLang.UK));
        assertEquals("twenty", service.convert(20L, ProvLang.UK));
        assertEquals("nineteen", service.convert(19L, ProvLang.UK));
    }

    @Test
    void handlesRepeatedUncachedValuesWithoutStateLeakage() throws ConversionException {
        assertEquals("twenty three", service.convert(23L, ProvLang.UK));
        assertEquals("twenty four", service.convert(24L, ProvLang.UK));
        assertEquals("twenty three", service.convert(23L, ProvLang.UK));
    }
}
