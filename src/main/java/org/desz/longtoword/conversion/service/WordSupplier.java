package org.desz.longtoword.conversion.service;

import static java.util.Arrays.asList;
import static java.util.OptionalInt.of;
import static org.apache.commons.lang3.StringUtils.EMPTY;
import static org.apache.commons.lang3.StringUtils.SPACE;
import static org.desz.longtoword.language.ProvLang.DE;

import org.desz.longtoword.conversion.results.Word;
import org.desz.longtoword.conversion.results.Word.WordBuilder;
import org.desz.longtoword.exceptions.WordCreationException;
import org.desz.longtoword.exceptions.HundredthConversionException;
import org.desz.longtoword.language.WordCache;

final class WordSupplier {

	private String processDeHun(final int num, final WordCache wordCache) {

		var hun = this.convertHundredth(num, wordCache);

		var l = asList(hun.split(SPACE));
		var sz = l.size();

		if (sz == 1) {
			return hun;
		}

		switch (sz) {

		case 2 -> {
			return num % 100 > 20 ? l.get(1) + wordCache.and() + l.get(0) : l.get(0) + l.get(1).substring(3);
		}

		case 3 -> {
			return l.get(0) + l.get(2) + l.get(1);
		}
		default -> throw new WordCreationException();

		}

	}

	Word buildWord(final ScopeParams scopedData) throws WordCreationException {
		WordBuilder wordBuilder = Word.builder();
		var wordCache = scopedData.wordCache();
		var numbers = scopedData.numbers();

		if (numbers.isEmpty()) {
			throw new WordCreationException("No number groups provided");
		}

		for (int index = 0; index < numbers.size(); index++) {
			var num = of(Integer.parseUnsignedInt(numbers.get(index), 10))
					.orElseThrow(WordCreationException::new);
			var size = numbers.size() - index;

			if (num != 0) {
				var hun = wordCache.id().equals(DE.name())
						? processDeHun(num, wordCache)
						: convertHundredth(num, wordCache);

				switch (size) {
				case 7 -> wordBuilder.quint(hun + wordCache.quint());
				case 6 -> wordBuilder.quadr(hun + wordCache.quadr());
				case 5 -> wordBuilder.trill(hun + wordCache.trill());
				case 4 -> wordBuilder.bill(hun + wordCache.bill());
				case 3 -> wordBuilder.mill(hun + wordCache.mill());
				case 2 -> wordBuilder.thou(hun + wordCache.thou());
				case 1 -> wordBuilder.hund(hun);
				default -> throw new WordCreationException();
				}
			}
		}

		return wordBuilder.build();
	}

	/**
	 * 
	 *
	 * @param num the integer to convert.
	 * @return the word.
	 *
	 * @throws HundredthConversionException
	 */
	private String convertHundredth(final int num, final WordCache wordCache) throws HundredthConversionException {

		var hun = (wordCache.wordForNbr(num / 100).orElseGet(() -> EMPTY) + wordCache.hund()).toLowerCase();
		var mod = num % 100;
		if (mod == 0) {
			return hun;
		}

		hun = num < 100 ? EMPTY : hun + SPACE + wordCache.and();
		var dec = wordCache.wordForNbr(mod);

		if (dec.isPresent()) {
			return hun + dec.get().toLowerCase();
		}
		int k = mod;// e.g., mod = 23
		mod %= 10;
		k -= mod;

		return hun + wordCache.wordForNbr(k).orElseGet(() -> EMPTY).toLowerCase() + SPACE
				+ wordCache.wordForNbr(mod).orElseGet(() -> EMPTY).toLowerCase();
	}

}
