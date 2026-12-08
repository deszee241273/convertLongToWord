package org.desz.longtoword.conversion.service;

import static java.util.Arrays.asList;
import static java.util.Objects.nonNull;
import static java.util.Objects.requireNonNull;
import static org.desz.longtoword.factory.WordForNumberSupplier.wcInstance;

import java.text.NumberFormat;
import java.util.Locale;

import org.desz.longtoword.conversion.decorators.DeDecorator;
import org.desz.longtoword.conversion.results.Word;
import org.desz.longtoword.exceptions.WordCreationException;
import org.desz.longtoword.exceptions.ConversionException;
import org.desz.longtoword.exceptions.DecoratorException;
import org.desz.longtoword.exceptions.HundredthConversionException;
import org.desz.longtoword.language.ProvLang;
import org.desz.longtoword.language.WordCache;

import lombok.extern.slf4j.Slf4j;

/**
 * @author des Converts number to word in target language.
 *
 */
@Slf4j
public final class LongToWordService {
	/**
	 *
	 * @param num      the long.
	 * @param provLang the ProvLang.
	 * @return the word.
	 * @throws ConversionException the ConversionException.
	 */

	public String convert(final long num, final ProvLang provLang) throws ConversionException {

		var pvl = requireNonNull(provLang);

		if (num < 0) {
			throw new ConversionException("Negative values are not supported: " + num);
		}

		var wordCache = wcInstance().get(pvl);

		if (num == 0) {
			return wordCache.wordForNbr(0).orElseThrow(ConversionException::new).toLowerCase();
		}

		// return if cache contains word.
		var hun = wordCache.wordForNbr((int) num);

		if (hun.isPresent()) {
			return hun.get().toLowerCase();
		}
		// compute the word.
		var formatter = NumberFormat.getIntegerInstance(Locale.UK);
		var numbers = asList(formatter.format(num).split(","));
		try {
			Word word = new WordSupplier().buildWord(new ScopeParams(wordCache, numbers));
			// decorate to DE format.
			if (pvl.equals(ProvLang.DE)) {
				var lastElem = Integer.parseUnsignedInt(numbers.getLast(), 10);
				var lastIsEin = lastElem % 100 == 1;
				var deWord = new DeDecorator(word, wordCache).pluraliseUnit();
				deWord = lastIsEin ? new DeDecorator(deWord, wordCache).pluraliseEin() : deWord;
				deWord = nonNull(deWord.thou())
						? new DeDecorator(deWord, wordCache).concatThouHund()
						: deWord;
				word = deWord;
			}
			var result = word.toString();
			log.info(String.format("%s converted to %s", num, result));
			return result;
		} catch (WordCreationException | HundredthConversionException | DecoratorException
				| NumberFormatException ex) {
			throw new ConversionException(ex.getMessage(), ex);
		}

	}

}
