package com.solvd.carrental;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class WordCounter {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(WordCounter.class);

    public void countUniqueWords() throws IOException {
        File inputFile = new File("src/main/resources/Finli_Iden_Truk_r2_2qm05.txt");
        String content = FileUtils.readFileToString(inputFile, "UTF-8");

        String[] words = StringUtils.split(content);
        Set<String> uniqueWords = new HashSet<>(Arrays.asList(words));

        String result = "Unique words count: " + uniqueWords.size();
        logger.info(result);

        File outputFile = new File("src/main/resources/result.txt");
        FileUtils.writeStringToFile(outputFile, result, "UTF-8");
        logger.info("Result written to result.txt");
    }
}