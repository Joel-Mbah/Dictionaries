/**
 * Name: Joel Mbah
 * Class: CMSC 204
 * Professor Huseyin Aygun
 * 10/26/2025
 * Project 4 Implementation
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DictionaryBuilderStudentTests {

    private DictionaryBuilder db;

    @BeforeEach
    public void setUp() {
        db = new DictionaryBuilder(17); 
    }

    @Test
    public void test01_addSingleWord_frequencyShouldBeOne() {
        db.addWord("orange");
        assertEquals(1, db.getFrequency("orange"), "Expected frequency of 'orange' to be 1.");
    }

    @Test
    public void test02_addWordWithPunctuation_shouldNormalize() {
        db.addWord("mango!");
        db.addWord("Mango?");
        db.addWord("mango");
        assertEquals(3, db.getFrequency("mango"), "Expected all variants of 'mango' to normalize.");
    }

    @Test
    public void test03_addSameWordDifferentCases_shouldBeSameEntry() {
        db.addWord("Watermelon");
        db.addWord("watermelon");
        db.addWord("WATERMELON");
        assertEquals(3, db.getFrequency("watermelon"), "Case differences should be ignored.");
    }

    //Multiple Words and Distinct Counts

    @Test
    public void test04_addDifferentWords_shouldTrackIndependently() {
        db.addWord("apple");
        db.addWord("banana");
        db.addWord("apple");
        db.addWord("grape");
        assertEquals(2, db.getFrequency("apple"));
        assertEquals(1, db.getFrequency("banana"));
        assertEquals(1, db.getFrequency("grape"));
    }

    //Removal Tests

    @Test
    public void test05_removeExistingWord_shouldDeleteCompletely() throws Exception {
        db.addWord("cherry");
        db.addWord("cherry");
        db.removeWord("cherry");
        assertEquals(0, db.getFrequency("cherry"), "Word should be fully removed.");
    }

    @Test
    public void test06_removeNonexistentWord_shouldThrowException() {
        assertThrows(DictionaryEntryNotFoundException.class, () -> db.removeWord("dragonfruit"),
                "Expected DictionaryEntryNotFoundException for missing word.");
    }

    //getAllWords Ordering Tests

    @Test
    public void test07_getAllWords_shouldReturnAlphabeticallySorted() {
        db.addWord("zebra");
        db.addWord("monkey");
        db.addWord("ant");
        List<String> all = db.getAllWords();
        assertEquals(List.of("ant", "monkey", "zebra"), all, "Expected alphabetical order.");
    }

    @Test
    public void test08_getAllWords_withDuplicates_shouldStillListUniqueWords() {
        db.addWord("dog");
        db.addWord("dog");
        db.addWord("cat");
        List<String> all = db.getAllWords();
        assertEquals(List.of("cat", "dog"), all, "Duplicates should not appear multiple times.");
    }

    // Edge Cases

    @Test
    public void test09_emptyDictionary_shouldReturnZeroFrequency() {
        assertEquals(0, db.getFrequency("nothing"), "Empty dictionary should report frequency 0.");
    }

    @Test
    public void test10_removeWord_fromEmptyDictionary_shouldThrow() {
        assertThrows(DictionaryEntryNotFoundException.class, () -> db.removeWord("ghostword"));
    }

    @Test
    public void test11_addEmptyAndSymbolWords_shouldIgnore() {
        db.addWord("");
        db.addWord("!!");
        assertEquals(0, db.getFrequency(""), "Empty input should not be stored.");
    }

    //Stress and Mixed Inputs

    @Test
    public void test12_mixedWordInputs_shouldHandleGracefully() {
        db.addWord("Goose,");
        db.addWord("goose");
        db.addWord("GOOSE!");
        db.addWord("swan");
        db.addWord("duck");
        assertEquals(3, db.getFrequency("goose"), "All 'goose' variants should normalize.");
        assertEquals(1, db.getFrequency("duck"));
        assertEquals(1, db.getFrequency("swan"));
    }

    @Test
    public void test13_getAllWords_afterMixedAddsAndRemoves_shouldBeAccurate() throws Exception {
        db.addWord("pear");
        db.addWord("kiwi");
        db.addWord("apple");
        db.removeWord("pear");
        List<String> words = db.getAllWords();
        assertEquals(List.of("apple", "kiwi"), words, "Expected remaining words only.");
    }

    @Test
    public void test14_largeBatchAdd_shouldMaintainCorrectCounts() {
        for (int i = 0; i < 50; i++) db.addWord("melon");
        for (int i = 0; i < 30; i++) db.addWord("berry");
        assertEquals(50, db.getFrequency("melon"));
        assertEquals(30, db.getFrequency("berry"));
    }
}
