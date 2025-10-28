package com.suslikov.labs_fx.features.lab3;

import com.suslikov.labs_fx.core.ResultPrinter;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lab3Controller {
    @FXML
    private TextArea consoleArea;

    @FXML
    private Button runButton;

    @FXML
    private Button loadDictionaryButton;

    @FXML
    private TextArea langBook;

    @FXML
    private TextArea langQuery;

    @FXML
    private TextField filePathField;

    private ResultPrinter resultPrinter;
    private Translator translator;

    public void setResultPrinter(ResultPrinter rp) {
        this.resultPrinter = rp;
        if (consoleArea != null) {
            rp.unbind();
            rp.bindTo(consoleArea);
        }
    }

    @FXML
    public void initialize() {
        translator = new Translator();

        if (runButton != null) {
            runButton.setOnAction(e -> translateText());
        }

        if (loadDictionaryButton != null) {
            loadDictionaryButton.setOnAction(e -> loadDictionaryFromFile());
        }

        // Устанавливаем начальные значения в словарь
        langBook.setText("look | смотреть\n" +
                "look forward | ожидать\n" +
                "dog | собака\n" +
                "to | в\n" +
                "the | \n" +
                "window | окно\n" +
                "cat | кошка");

        langQuery.setText("dog look to the window, cat look forward");

        filePathField.setPromptText("Enter dictionary file path or use button to browse");

        if (resultPrinter != null) {
            resultPrinter.println("=== TRANSLATOR PROGRAM ===");
            resultPrinter.println("Ready for translation!");
            resultPrinter.println("Edit dictionary above or load dictionary text from file");
            resultPrinter.println("Press 'Translate' to load dictionary and translate text");
        }
    }

    @FXML
    public void loadDictionaryFromFile() {
        if (resultPrinter == null) return;

        resultPrinter.clear();
        resultPrinter.println("=== TRANSLATOR PROGRAM ===");

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Dictionary File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text Files", "*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile == null) {
            resultPrinter.println("No file selected.");
            return;
        }

        String filePath = selectedFile.getAbsolutePath();
        filePathField.setText(filePath);

        try {
            // Загружаем словарь через Translator
            translator.loadDictionary(filePath);

            // Обновляем текстовое поле содержимым файла
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            StringBuilder fileContent = new StringBuilder();
            for (String line : lines) {
                fileContent.append(line).append("\n");
            }
            langBook.setText(fileContent.toString());

            resultPrinter.println("Dictionary loaded successfully from file!");
            resultPrinter.println("Loaded " + translator.getDictionary().size() + " words");
            resultPrinter.println("Now you can enter text to translate");

        } catch (InvalidFileFormatException e) {
            resultPrinter.println("Invalid file format: " + e.getMessage());
        } catch (FileReadException e) {
            resultPrinter.println("File read error: " + e.getMessage());
        } catch (Exception e) {
            resultPrinter.println("Failed to load dictionary: " + e.getMessage());
        }
    }

    public void translateText() {
        if (resultPrinter == null || translator == null) return;

        resultPrinter.clear();
        resultPrinter.println("=== TRANSLATOR PROGRAM ===");

        // ШАГ 1: ЗАПОЛНЯЕМ СЛОВАРЬ ИЗ ТЕКСТА В GUI
        resultPrinter.println("Loading dictionary from text field...");
        boolean dictionaryLoaded = loadDictionaryFromCurrentText();

        if (!dictionaryLoaded) {
            resultPrinter.println("Error: Cannot translate with empty dictionary");
            return;
        }

        resultPrinter.println("Dictionary loaded successfully: " + translator.getDictionary().size() + " words");

        // ШАГ 2: ПРОВЕРЯЕМ ВХОДНОЙ ТЕКСТ
        String input = langQuery.getText().trim();

        if (input.isEmpty()) {
            resultPrinter.println("Error: Please enter text to translate");
            return;
        }

        resultPrinter.println("Input text: " + input);

        // ШАГ 3: ВЫПОЛНЯЕМ ПЕРЕВОД
        resultPrinter.println("Translating...");
        String translation = translator.translate(input);

        // ШАГ 4: ВЫВОДИМ РЕЗУЛЬТАТ
        resultPrinter.println("=== TRANSLATION RESULT ===");
        resultPrinter.println("Input: " + input);
        resultPrinter.println("Translation: " + translation);
    }

    private boolean loadDictionaryFromCurrentText() {
        try {
            String dictionaryText = langBook.getText();
            translator.loadDictionaryFromString(dictionaryText);
            return true;

        } catch (InvalidFileFormatException e) {
            resultPrinter.println("Invalid dictionary format: " + e.getMessage());
            return false;
        } catch (Exception e) {
            resultPrinter.println("Error loading dictionary from text: " + e.getMessage());
            return false;
        }
    }

    @FXML
    public void onClear() {
        if (resultPrinter != null) {
            resultPrinter.clear();
            resultPrinter.println("=== TRANSLATOR PROGRAM ===");
            resultPrinter.println("Ready for translation!");
            resultPrinter.println("Press 'Translate' to load dictionary and translate text");
        }
        langQuery.clear();
    }

    @FXML
    public void onResetDictionary() {
        langBook.setText("look | смотреть\n" +
                "look forward | ожидать\n" +
                "dog | собака\n" +
                "to | в\n" +
                "the | \n" +
                "window | окно\n" +
                "cat | кошка");

        if (resultPrinter != null) {
            resultPrinter.println("Dictionary text reset to default");
            resultPrinter.println("Now press 'Translate' to load dictionary and translate");
        }
    }
}