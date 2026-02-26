package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;

public class SpellCheckerTest {

	private SpellChecker checker;

	@Before
	public void setup() {
		checker = new SpellChecker();
	}

	@Test
	public void testDictSize() {
		int dictSize = checker.getDictSize();
		assertEquals(0, dictSize);
	}

	@Test
	public void testAddWord() {
		checker.addToDict("Pie");
		int dictSize = checker.getDictSize();
		assertEquals(1, dictSize);
	}

	@Test
	public void testAddKnownWord() {
		checker.addToDict("Pie");
		int oldDictSize = checker.getDictSize();
		checker.addToDict("Pie");
		int newDictSize = checker.getDictSize();
		assertEquals(oldDictSize, newDictSize);
	}

	@Test
	public void testSpellCheckValid() {
		checker.addToDict("Pie");
		boolean isWord = checker.check("Pie");
		assert(isWord);
	}

	@Test
	public void testSpellCheckInvalid() {
		checker.addToDict("Pie");
		boolean isWord = checker.check("notpie");
		assert(!isWord);
	}

	@Test
	public void testSpellCheckCaseInsensitive() {
		checker.addToDict("Pie");
		boolean isWordCapitalized = checker.check("Pie");
		boolean isWordLowercase = checker.check("pie");
		assertEquals(isWordCapitalized, isWordLowercase);
	}

	@Test
	public void testRecommendInvalid() {
		checker.addToDict("Pie");
		String recommendation = checker.recommend("Pei");
		assertEquals("Pie", recommendation);
	}

	@Test
	public void testRecommendValid() {
		checker.addToDict("Pie");
		String recommendation = checker.recommend("Pie");
		assertEquals("Pie", recommendation);
	}

	@Test
	public void testAutoComplete() {
		checker.addToDict("Pie");
		String completion = checker.complete("P");
		assertEquals("ie", completion);
	}

	@Test
	public void testIgnoreProperNouns() {
		boolean isWord = checker.check("Vienna");
		assertEquals(true, isWord);
	}

}
