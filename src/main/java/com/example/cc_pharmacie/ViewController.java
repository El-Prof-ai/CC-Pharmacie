package com.example.cc_pharmacie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.*;

public class ViewController {

    @FXML
    private TextField inputText;
    @FXML
    private TextField repeatCount;
    @FXML
    private TextField repeatCountMatrix;
    @FXML
    private ComboBox<String> animationComboBox;
    @FXML
    private ComboBox<String> animationMatrixComboBox;
    @FXML
    private Button addTextAnimation;
    @FXML
    private Button addMatrixAnimation;
    @FXML
    private Button removeMatrix;
    @FXML
    private TextArea textAnimationsArea;
    @FXML
    private TextArea matrixAnimationsArea;
    @FXML
    private ProgressBar progressBar;
    @FXML
    private ProgressBar matrixProgressBar;
    @FXML
    private HBox matrixHbox;
    @FXML
    private GridPane ledMatrix;

    private final List<Matrix> matrixList = new ArrayList<>();
    private final Map<String, int[]> digitMap = new HashMap<>();
    private final Map<Integer, Map<String, Integer>> textAnimations = new HashMap<>();
    private final Map<Integer, Map<String, Integer>> matrixAnimations = new HashMap<>();
    private int t_position = 1;
    private int m_position = 1;
    private int matrixCount = 1;

    public void initialize() {
        // Initialisation des animations
        animationComboBox.getItems().addAll("Défiler Avant", "Statique", "Défiler Arrière", "Clignoter");
        animationMatrixComboBox.getItems().addAll("Défiler Avant", "Statique", "Défiler Arrière", "Clignoter");
        List<List<Integer>> ledStates = new ArrayList<>();

        Matrix matrix = new Matrix("ledMatrix");
        matrixList.add(matrix);

        // Remplir le GridPane avec des boutons pour une matrice 8x8
        for (int row = 0; row < 8; row++) {
            List<Integer> rowStates = new ArrayList<>();
            ledStates.add(rowStates);
            for (int col = 0; col < 8; col++) {
                addLedButton(ledMatrix, row, col, rowStates);
            }
        }

        matrix.setLedStates(ledStates);

        digitMap.put("0", new int[]{1, 1, 1, 1});
        digitMap.put("1", new int[]{1, 1, 1, 0});
        digitMap.put("2", new int[]{1, 1, 0, 1});
        digitMap.put("3", new int[]{1, 1, 0, 0});
        digitMap.put("4", new int[]{1, 0, 1, 1});
        digitMap.put("5", new int[]{1, 0, 1, 0});
        digitMap.put("6", new int[]{1, 0, 0, 1});
        digitMap.put("7", new int[]{1, 0, 0, 0});
        digitMap.put("8", new int[]{0, 1, 1, 1});
        digitMap.put("9", new int[]{0, 1, 1, 0});
        digitMap.put("A", new int[]{0, 1, 0, 1});
        digitMap.put("B", new int[]{0, 1, 0, 0});
        digitMap.put("C", new int[]{0, 0, 1, 1});
        digitMap.put("D", new int[]{0, 0, 1, 0});
        digitMap.put("E", new int[]{0, 0, 0, 1});
        digitMap.put("F", new int[]{0, 0, 0, 0});
    }

    private void addLedButton(GridPane gridPane, int row, int col, List<Integer> rowStates) {
        Button ledButton = new Button();
        ledButton.setPrefWidth(25.0);
        ledButton.setPrefHeight(20.0);
        ledButton.setStyle("-fx-background-radius: 50%; -fx-background-color: #E5F5E0;");
        ledButton.setOnAction(event -> toggleLed(event,gridPane, row, col));

        gridPane.add(ledButton, col, row);
        rowStates.add(0);
    }

    @FXML
    private void toggleLed(javafx.event.ActionEvent event, GridPane gridPane, int row, int column) {
        Button ledButton = (Button) event.getSource();

        if (ledButton.getStyle().contains("E5F5E0")) {
            ledButton.setStyle("-fx-background-radius: 50%; -fx-background-color: #00FF00;"); // Changer à vert foncé
            updateLedState(gridPane, row, column, 1);
        } else {
            ledButton.setStyle("-fx-background-radius: 50%; -fx-background-color: #E5F5E0;"); // Rétablir la couleur originale
            updateLedState(gridPane, row, column, 0);
        }
    }
    private void updateLedState(GridPane gridPane, int row, int column, int state) {
        for (Matrix matrix : matrixList){
            if (Objects.equals(matrix.getMatrixName(), gridPane.getId())){
                matrix.getLedStates().get(row).set(column, state);
            }
        }
    }

    @FXML
    private  void addAnimations( ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        String buttonId = clickedButton.getId();

        if ("addTextAnimation".equals(buttonId)) {
            String animationName = animationComboBox.getValue();
            int count = repeatCount.getText().isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(repeatCount.getText());
            HashMap<String, Integer> newAnimation = new HashMap<>();
            newAnimation.put(animationName, count);
            textAnimations.put(t_position, newAnimation);
            textAnimationsArea.appendText(t_position + ". " + animationName + " : répéter " + count + " fois \n");
            t_position++;
        } else if ("addMatrixAnimation".equals(buttonId)) {
            String animationName = animationMatrixComboBox.getValue();
            int count = repeatCountMatrix.getText().isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(repeatCountMatrix.getText());
            HashMap<String, Integer> newAnimation = new HashMap<>();
            newAnimation.put(animationName, count);
            matrixAnimations.put(m_position, newAnimation);
            matrixAnimationsArea.appendText(m_position + ". " +animationName + " : répéter " + count + " fois \n");
            m_position++;
        }
    }

    @FXML
    private void generateButton() {
        progressBar.setVisible(true);
        String text = inputText.getText();

        Constructor builder = new Constructor();
        builder.createBinaryCode(StringToMatrix(text), textAnimations);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Generate binary file"); // Titre de l'alerte
        alert.setHeaderText("Congrats!!!"); // En-tête de l'alerte
        alert.setContentText("Your 6 binary files have been generated"); // Contenu de l'alerte

        alert.showAndWait();
        progressBar.setVisible(false);

        for (Matrix matrix : StringToMatrix(text)){
            System.out.println(matrix.getMatrixName() + matrix.getLedStates());
        }
    }

    private List<Matrix> StringToMatrix(String string){
        List<Matrix> textToMatrixList = new ArrayList<>();
        int temp = 1;

        for (char character : string.toCharArray()) {
            System.out.println(character);
            Matrix characterMatrix = new Matrix(String.valueOf(character)+temp);

            List<List<Integer>> tempLedStates = new ArrayList<>();
            List<List<Integer>> textToLedStates = new ArrayList<>();

            String[] characterHex = characterLibrary.getCharacterHex(character);

            for (String digit : characterHex) {
                List<Integer> binaryDigits = new ArrayList<>();
                int[] binaryDigit = digitMap.get(digit);
                for (int j = 0; j < binaryDigit.length; j++) {
                    binaryDigits.add(binaryDigit[j]);
                }
                tempLedStates.add(binaryDigits);
            }
            for (int i = 0; i < tempLedStates.size(); i += 2) {
                List<Integer> pair = new ArrayList<>();
                pair.addAll(tempLedStates.get(i));
                pair.addAll(tempLedStates.get(i + 1));
                textToLedStates.add(pair);
            }
            characterMatrix.setLedStates(textToLedStates);
            textToMatrixList.add(characterMatrix);
            temp++;
        }
        return  textToMatrixList;
    }

    @FXML
    private void generateMatrixButton(){
        matrixProgressBar.setVisible(true);
        matrixCount++;

        Constructor builder = new Constructor();
        builder.createBinaryCode(matrixList, matrixAnimations);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Generate binary file");
        alert.setHeaderText("Congrats!!!");
        alert.setContentText("Your " + matrixCount +" binary files have been generated"); // Contenu de l'alerte

        alert.showAndWait();
        matrixProgressBar.setVisible(false);
    }

    @FXML
    private void addMatrix() {
        matrixCount++;

        GridPane newMatrix = new GridPane();
        newMatrix.setStyle("-fx-background-color: #00072D; -fx-background-radius: 8; -fx-border-color: #e9ecef; -fx-border-radius: 8;");
        newMatrix.setHgap(3.0);
        newMatrix.setVgap(3.0);
        newMatrix.setPadding(new Insets(10.0, 10.0, 10.0, 10.0));
        newMatrix.setPrefHeight(260.0);
        newMatrix.setPrefWidth(262.0);

        for (int i = 0; i < 8; i++) {
            ColumnConstraints columnConstraints = new ColumnConstraints();
            columnConstraints.setHgrow(Priority.SOMETIMES);
            columnConstraints.setMinWidth(10.0);
            columnConstraints.setPrefWidth(30.0);
            newMatrix.getColumnConstraints().add(columnConstraints);
        }

        for (int i = 0; i < 8; i++) {
            RowConstraints rowConstraints = new RowConstraints();
            rowConstraints.setMaxHeight(100.0);
            rowConstraints.setMinHeight(10.0);
            rowConstraints.setPrefHeight(30.0);
            rowConstraints.setVgrow(Priority.SOMETIMES);
            newMatrix.getRowConstraints().add(rowConstraints);
        }

        String matrixName = "ledMatrix_" + (matrixCount-1);
        newMatrix.setId(matrixName);

        Matrix matrix = new Matrix(matrixName);
        matrixList.add(matrix);

        List<List<Integer>> ledStates = new ArrayList<>();

        for (int row = 0; row < 8; row++) {
            List<Integer> rowStates = new ArrayList<>();
            ledStates.add(rowStates);
            for (int col = 0; col < 8; col++) {
                addLedButton( newMatrix, row, col, rowStates);
            }
        }

        matrix.setLedStates(ledStates);

        matrixHbox.getChildren().add(newMatrix);
        removeMatrix.setDisable(false);
    }

    @FXML
    private void removeMatrix() {
        if (matrixCount > 1) {
            matrixCount--;
            matrixHbox.getChildren().removeLast();
            matrixList.removeLast();
        }
        else {
            removeMatrix.setDisable(true);
        }
    }
}