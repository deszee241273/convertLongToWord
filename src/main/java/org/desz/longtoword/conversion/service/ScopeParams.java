package org.desz.longtoword.conversion.service;

import java.util.List;

import org.desz.longtoword.language.WordCache;

public record ScopeParams(WordCache wordCache, List<String> numbers) {

}
