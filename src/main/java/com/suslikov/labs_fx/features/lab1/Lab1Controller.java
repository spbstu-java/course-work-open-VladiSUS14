package com.suslikov.labs_fx.features.lab1;

import com.suslikov.labs_fx.core.ResultPrinter;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;


public class Lab1Controller {

    @FXML
    private TextArea consoleArea;
    @FXML
    private Button runButton;
    @FXML
    private ComboBox<String> movementSelector;
    @FXML
    private TextField startLocationField;
    @FXML
    private TextField destinationField;
    @FXML
    private Button clearButton;

    private ResultPrinter resultPrinter;
    private Hero hero;

    @FXML
    public void initialize() {
        // Инициализация героя
        hero = new Hero("Arthur");

        // Настройка выбора типа движения
        movementSelector.getItems().addAll("Walk", "Horse", "Fly", "Teleport");
        movementSelector.setValue(movementSelector.getItems().getFirst());

        // Настройка полей локаций
        if (startLocationField != null) {
            startLocationField.setPromptText("Enter start location");
        }
        if (destinationField != null) {
            destinationField.setPromptText("Enter destination");
        }

        // Обработчик кнопки отправки
        if (runButton != null) {
            runButton.setOnAction(e -> executeMovement());
        }

        if (clearButton != null) {
            clearButton.setOnAction(e -> onClear());
        }

        // Начальное сообщение
        printWelcomeMessage();
    }

    public void setResultPrinter(ResultPrinter rp) {
        this.resultPrinter = rp;
        if (consoleArea != null) {
            rp.unbind();
            rp.bindTo(consoleArea);
        }
    }

    private void printWelcomeMessage() {
        if (resultPrinter != null) {
            resultPrinter.println("=== HERO MOVEMENT GAME ===");
            resultPrinter.println("Hero: " + hero.getName());
            resultPrinter.println("Current movement: " + hero.getCurrentMove());
            resultPrinter.println("Enter locations and select movement type, then press the button");
        }
    }

    private void executeMovement() {
        if (resultPrinter == null) return;

        // Получаем данные из полей ввода
        String from = startLocationField.getText().trim();
        String to = destinationField.getText().trim();
        String movementType = movementSelector.getValue();

        // Устанавливаем стратегию движения
        setMovementStrategy(movementType);

        // Если указаны обе локации - выполняем перемещение
        if (!from.isEmpty() && !to.isEmpty()) {
            resultPrinter.println("Moving from '" + from + "' to '" + to + "'...");
            hero.move(from, to);
        } else if (from.isEmpty() && to.isEmpty()) {
            // Если локации не указаны - просто меняем тип движения
            resultPrinter.println("Movement type changed to: " + movementType);
        } else {
            // Если указана только одна локация - ошибка
            resultPrinter.println("Error: Please specify both start and destination locations!");
            return;
        }

        // Обновляем информацию о текущем движении
        resultPrinter.println("Current movement: " + hero.getCurrentMove());
    }

    private void setMovementStrategy(String movementType) {
        switch (movementType) {
            case "Walk":
                hero.setMoveStrategy(new WalkStrategy());
                break;
            case "Horse":
                hero.setMoveStrategy(new HorseStrategy());
                break;
            case "Fly":
                hero.setMoveStrategy(new FlyStrategy());
                break;
            case "Teleport":
                hero.setMoveStrategy(new TeleportStrategy());
                break;
            default:
                hero.setMoveStrategy(new WalkStrategy());
        }
    }

    public void onClear() {
        if (resultPrinter != null) {
            resultPrinter.clear();
            printWelcomeMessage();
        }

        // Очищаем поля ввода
        if (startLocationField != null) startLocationField.clear();
        if (destinationField != null) destinationField.clear();
        if (movementSelector != null) movementSelector.setValue("Walk");
    }
}