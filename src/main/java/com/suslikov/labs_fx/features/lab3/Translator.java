package com.suslikov.labs_fx.features.lab3;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Translator {
    private final Map<String, String> dictionary;
    private final List<String> sortedKeys;

    public Translator() {
        this.dictionary = new HashMap<>();
        this.sortedKeys = new ArrayList<>();
    }

    public boolean loadDictionary(String filePath) throws InvalidFileFormatException, FileReadException {
        dictionary.clear();
        sortedKeys.clear();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(filePath), "UTF-8"))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                int separatorIndex = line.indexOf('|');
                if (separatorIndex == -1) {
                    throw new InvalidFileFormatException("Invalid format at line " + lineNumber + ": " + line);
                }

                String word = line.substring(0, separatorIndex).trim().toLowerCase();
                String translation = line.substring(separatorIndex + 1).trim();

                if (word.isEmpty()) {
                    throw new InvalidFileFormatException("Empty word at line " + lineNumber);
                }

                dictionary.put(word, translation);
            }

            // Сортируем ключи по длине (самые длинные сначала)
            sortedKeys.addAll(dictionary.keySet());
            sortedKeys.sort((a, b) -> Integer.compare(b.length(), a.length()));

            return true;

        } catch (IOException e) {
            throw new FileReadException("Error reading file: " + e.getMessage(), e);
        }
    }

    public String translate(String text) {
        if (text == null || text.trim().isEmpty()) {
            return text;
        }

        String[] words = text.split("\\s+");
        List<String> result = new ArrayList<>();

        int i = 0;
        while (i < words.length) {
            String longestMatch = null;

            // Ищем самое длинное совпадение
            for (String key : sortedKeys) {
                String[] keyWords = key.split("\\s+");
                if (i + keyWords.length <= words.length) {
                    boolean match = true;

                    // Проверяем совпадение всех слов ключа
                    for (int j = 0; j < keyWords.length; j++) {
                        if (!words[i + j].toLowerCase().equals(keyWords[j])) {
                            match = false;
                            break;
                        }
                    }

                    if (match) {
                        longestMatch = key;
                        break; // Нашли самое длинное совпадение
                    }
                }
            }

            if (longestMatch != null) {
                // Добавляем перевод
                result.add(dictionary.get(longestMatch));
                i += longestMatch.split("\\s+").length;
            } else {
                // Слова нет в словаре - оставляем как есть
                result.add(words[i]);
                i++;
            }
        }

        return String.join(" ", result);
    }

    public Map<String, String> getDictionary() {
        return Collections.unmodifiableMap(dictionary);
    }

    public List<String> getSortedKeys() {
        return Collections.unmodifiableList(sortedKeys);
    }

    // Метод для загрузки словаря из строки (для GUI)
    public void loadDictionaryFromString(String dictionaryText) throws InvalidFileFormatException {
        dictionary.clear();
        sortedKeys.clear();

        if (dictionaryText == null || dictionaryText.trim().isEmpty()) {
            throw new InvalidFileFormatException("Dictionary text is empty");
        }

        String[] lines = dictionaryText.split("\n");
        int lineNumber = 0;

        for (String line : lines) {
            lineNumber++;
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            int separatorIndex = line.indexOf('|');
            if (separatorIndex == -1) {
                throw new InvalidFileFormatException("Invalid format at line " + lineNumber + ": " + line);
            }

            String word = line.substring(0, separatorIndex).trim().toLowerCase();
            String translation = line.substring(separatorIndex + 1).trim();

            if (word.isEmpty()) {
                throw new InvalidFileFormatException("Empty word at line " + lineNumber);
            }

            dictionary.put(word, translation);
        }

        // Сортируем ключи по длине (самые длинные сначала)
        sortedKeys.addAll(dictionary.keySet());
        sortedKeys.sort((a, b) -> Integer.compare(b.length(), a.length()));
    }
}