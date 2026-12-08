package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.List;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private TextField levelField;

    @FXML
    private Button saveButton;

    @FXML
    private Button resetButton;

    @FXML
    private Label messageLabel;

    @FXML
    private VBox characterListVBox;

    @FXML
    private CheckBox filterMageCheckBox;

    @FXML
    private Label statusTotalLabel;

    @FXML
    private Label statusAvgLabel;

    private CharacterManager manager;

    @FXML
    public void initialize() {
        typeComboBox.getItems().setAll(CharacterType.values());
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    private String validateName(String rawName) {
        if (rawName == null || rawName.isEmpty()) {
            return "Nama karakter tidak boleh kosong.";
        }
        if (manager != null && manager.isNameTaken(rawName)) {
            return "Nama \"" + rawName + "\" sudah digunakan.";
        }
        return null;
    }

    @FXML
    private void handleSave() {
        String cleanName = nameField.getText() == null ? "" : nameField.getText().trim();
        String nameError = validateName(cleanName);
        if (nameError != null) {
            showError(nameError);
            return;
        }

        CharacterType selectedType = typeComboBox.getValue();
        if (selectedType == null) {
            showError("Silakan pilih Role karakter terlebih dahulu.");
            return;
        }

        String rawLevel = levelField.getText() == null ? "" : levelField.getText().trim();
        int level;
        try {
            level = Integer.parseInt(rawLevel);
        } catch (NumberFormatException e) {
            showError("Level harus berupa angka bulat valid.");
            return;
        }

        try {
            Character newChar = new Character(cleanName, selectedType, level);
            boolean saved = manager.addCharacter(newChar);
            if (!saved) {
                showError("Gagal menyimpan: karakter duplikat.");
                return;
            }

            clearInputs();
            showSuccess("Karakter \"" + newChar.getName() + "\" berhasil disimpan!");
            refreshList();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void handleReset() {
        clearInputs();
        messageLabel.setText("");
    }

    @FXML
    private void handleFilterChange() {
        refreshList();
    }

    private void refreshList() {
        if (manager == null) {
            return;
        }

        characterListVBox.getChildren().clear();
        List<Character> allCharacters = manager.getAllCharacters();
        boolean onlyMage = filterMageCheckBox != null && filterMageCheckBox.isSelected();

        int displayedCount = 0;
        for (Character c : allCharacters) {
            if (onlyMage && c.getType() != CharacterType.MAGE) {
                continue;
            }
            characterListVBox.getChildren().add(createCharacterCard(c));
            displayedCount++;
        }

        if (displayedCount == 0) {
            Label emptyLabel = new Label(
                    onlyMage ? "Tidak ada karakter bertipe MAGE." : "Belum ada karakter. Tambahkan lewat form di sebelah kiri."
            );
            emptyLabel.setStyle("-fx-text-fill: #7f8c8d; -fx-font-style: italic;");
            characterListVBox.getChildren().add(emptyLabel);
        }

        statusTotalLabel.setText("Total Karakter: " + manager.getTotalCharacters());
        statusAvgLabel.setText(String.format("Rata-rata Level: %.1f", manager.getAverageLevel()));
    }

    private HBox createCharacterCard(Character c) {
        HBox card = new HBox(15);
        card.setPadding(new Insets(12, 16, 12, 16));
        card.setStyle("-fx-background-color: white; -fx-border-color: #dcdde1; -fx-border-radius: 6; -fx-background-radius: 6;");

        VBox leftInfo = new VBox(4);
        Label nameLbl = new Label(c.getName() + "  [" + c.getType() + "]");
        nameLbl.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");
        Label levelLbl = new Label("Level " + c.getLevel());
        levelLbl.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 12px;");
        leftInfo.getChildren().addAll(nameLbl, levelLbl);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox rightStats = new VBox(4);
        Label hpLbl = new Label("HP: " + c.getHitPoints());
        hpLbl.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        Label atkLbl = new Label("ATK: " + c.getAttackPower());
        atkLbl.setStyle("-fx-text-fill: #e67e22; -fx-font-weight: bold;");
        rightStats.getChildren().addAll(hpLbl, atkLbl);

        card.getChildren().addAll(leftInfo, spacer, rightStats);
        return card;
    }

    private void clearInputs() {
        nameField.clear();
        typeComboBox.setValue(null);
        levelField.clear();
    }

    private void showError(String msg) {
        messageLabel.setStyle("-fx-text-fill: #c0392b; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }

    private void showSuccess(String msg) {
        messageLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }
}