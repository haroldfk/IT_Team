package bg.tuvarna.sit.ps.it_team.controllers;

import bg.tuvarna.sit.ps.it_team.model.Developer;
import bg.tuvarna.sit.ps.it_team.model.Level;
import bg.tuvarna.sit.ps.it_team.model.Technology;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class DeveloperController {

    @FXML
    private TextField nameField;
    @FXML
    public Label errorStatusLabel;
    @FXML
    public Label successStatusLabel;

    @FXML
    private ComboBox<Level> levelCombo;
    @FXML
    private ListView<Technology> techListView;
    @FXML
    private TableView<Developer> developerTable;
    @FXML
    private TableColumn<Developer, String> colName;
    @FXML
    private TableColumn<Developer, Level> colLevel;
    @FXML
    private TableColumn<Developer, List<Technology>> colSkills;

    private final ObservableList<Developer> developersData;

    public DeveloperController() {
        developersData = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {

        initComboBox();

        initListView();

        initTableView();

        errorStatusLabel.setVisible(false);
        successStatusLabel.setVisible(false);
    }

    private void initComboBox() {

        levelCombo.setItems(FXCollections.observableArrayList(Level.values()));
    }

    private void initListView() {

        techListView.setItems(FXCollections.observableArrayList(Technology.values()));
        techListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    private void initTableView() {

        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colLevel.setCellValueFactory(new PropertyValueFactory<>("level"));
        colSkills.setCellValueFactory(new PropertyValueFactory<>("skills"));

        developerTable.setItems(developersData);
    }

    @FXML
    protected void handleAddDeveloper() {
        String name = nameField.getText();
        Level level = levelCombo.getValue();
        List<Technology> selectedTechs = techListView.getSelectionModel().getSelectedItems();

        boolean isCreated = createDeveloper(name, level, selectedTechs);

        if (isCreated) {
            clearForm();
            displayMessage("Successfully added!", false);
        } else {
            displayMessage("Please, enter a name and at least one skill!", true);
        }
    }

    private boolean createDeveloper(String name, Level level, List<Technology> selectedTechs) {
        try {
            Developer newDev = new Developer(name, level, selectedTechs);
            return developersData.add(newDev);
        } catch (IllegalArgumentException e) {
            displayMessage(e.getMessage(), true);
        }
        return false;
    }

    private void clearForm() {
        nameField.clear();
        techListView.getSelectionModel().clearSelection();
        levelCombo.getSelectionModel().clearSelection();
    }

    private void displayMessage(String message, boolean isError) {
        (isError ? errorStatusLabel : successStatusLabel).setText(message);
        errorStatusLabel.setVisible(isError);
        successStatusLabel.setVisible(!isError);
    }

    @FXML
    protected void handleDeleteDeveloper() {

        Developer selectedDeveloper =
                developerTable.getSelectionModel().getSelectedItem();

        if (selectedDeveloper != null) {

            developersData.remove(selectedDeveloper);
            displayMessage("Developer removed successfully!", false);

        } else {

            displayMessage("Please select a developer!", true);
        }
    }
}

