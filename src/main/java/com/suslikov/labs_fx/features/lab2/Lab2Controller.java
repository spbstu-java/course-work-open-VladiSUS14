package com.suslikov.labs_fx.features.lab2;

import com.suslikov.labs_fx.core.ResultPrinter;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

public class Lab2Controller {
    @FXML
    private TextArea consoleArea;

    @FXML
    private Button runButton;

    @FXML
    private Button clearButton;

    private ResultPrinter resultPrinter;

    public void setResultPrinter(ResultPrinter rp) {
        this.resultPrinter = rp;
        if (consoleArea != null) {
            rp.unbind();
            rp.bindTo(consoleArea);
        }
    }

    @FXML
    public void initialize() {
        if (runButton != null) {
            runButton.setOnAction(e -> run());
        }
        if (clearButton != null) {
            clearButton.setOnAction(e -> onClear());
        }
    }

    public void run() {
        if (resultPrinter == null) return;

        resultPrinter.clear();

        // Создаем экземпляр AnnotatedClass и передаем ему resultPrinter
        AnnotatedClass annotatedClass = new AnnotatedClass();
        annotatedClass.setResultPrinter(resultPrinter);

        resultPrinter.println("=== Invoking annotated methods ===");
        MethodInvoker.invokeAnnotatedMethods(annotatedClass, resultPrinter);

        resultPrinter.println("\n=== Direct public method calls ===");
        // Публичные методы можно вызывать напрямую
        annotatedClass.publicMethod1("Hello");
        annotatedClass.publicMethod2(5, 3);
    }

    @FXML
    public void onClear() {
        if (resultPrinter != null) resultPrinter.clear();
    }
}