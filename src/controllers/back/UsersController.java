package controllers.back;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.User;
import services.UserService;

import java.sql.SQLException;
import java.util.regex.Pattern;

public class UsersController {

    @FXML private TextField tfSearch;
    @FXML private TextField tfFullName;
    @FXML private TextField tfEmail;
    @FXML private ComboBox<String> cbRole;

    @FXML private TableView<User> tvUsers;
    @FXML private TableColumn<User, Integer> colId;
    @FXML private TableColumn<User, String> colFullName;
    @FXML private TableColumn<User, String> colEmail;
    @FXML private TableColumn<User, String> colRole;

    private final UserService userService = new UserService();
    private final ObservableList<User> masterData = FXCollections.observableArrayList();

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @FXML
    public void initialize() {
        cbRole.setItems(FXCollections.observableArrayList("ADMIN", "USER"));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));

        refreshTable();

        // Recherche + tri
        FilteredList<User> filtered = new FilteredList<>(masterData, p -> true);
        tfSearch.textProperty().addListener((obs, oldV, newV) -> {
            String q = newV == null ? "" : newV.trim().toLowerCase();
            filtered.setPredicate(u -> {
                if (q.isEmpty()) return true;
                return u.getFullName().toLowerCase().contains(q)
                        || u.getEmail().toLowerCase().contains(q)
                        || u.getRole().toLowerCase().contains(q);
            });
        });

        SortedList<User> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tvUsers.comparatorProperty());
        tvUsers.setItems(sorted);

        // Quand on clique une ligne, remplir le formulaire
        tvUsers.getSelectionModel().selectedItemProperty().addListener((obs, o, u) -> {
            if (u != null) {
                tfFullName.setText(u.getFullName());
                tfEmail.setText(u.getEmail());
                cbRole.setValue(u.getRole());
            }
        });

        // Désactiver Update/Delete si rien sélectionné
        // (optionnel mais propre)
        // Exemple: tu peux aussi binder sur les boutons via Scene Builder si tu veux.
    }

    private void refreshTable() {
        masterData.setAll(userService.findAll());
    }

    @FXML
    private void handleAdd() {
        String fullName = tfFullName.getText() == null ? "" : tfFullName.getText().trim();
        String email = tfEmail.getText() == null ? "" : tfEmail.getText().trim();
        String role = cbRole.getValue();

        String err = validate(fullName, email, role, null);
        if (err != null) { showError(err); return; }

        try {
            User u = new User(0, fullName, email, role);
            int id = userService.insert(u);
            if (id > 0) {
                handleClear();
                refreshTable();
                showInfo("Utilisateur ajouté.");
            }
        } catch (SQLException ex) {
            showError("Erreur DB: " + ex.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        User selected = tvUsers.getSelectionModel().getSelectedItem();
        if (selected == null) { showError("Sélectionne un utilisateur à modifier."); return; }

        String fullName = tfFullName.getText() == null ? "" : tfFullName.getText().trim();
        String email = tfEmail.getText() == null ? "" : tfEmail.getText().trim();
        String role = cbRole.getValue();

        String err = validate(fullName, email, role, selected.getId());
        if (err != null) { showError(err); return; }

        try {
            selected.setFullName(fullName);
            selected.setEmail(email);
            selected.setRole(role);

            userService.update(selected);
            refreshTable();
            showInfo("Utilisateur modifié.");
        } catch (SQLException ex) {
            showError("Erreur DB: " + ex.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        User selected = tvUsers.getSelectionModel().getSelectedItem();
        if (selected == null) { showError("Sélectionne un utilisateur à supprimer."); return; }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation");
        confirm.setHeaderText("Supprimer l'utilisateur ?");
        confirm.setContentText(selected.getFullName() + " (" + selected.getEmail() + ")");
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;

        try {
            userService.delete(selected.getId());
            handleClear();
            refreshTable();
            showInfo("Utilisateur supprimé.");
        } catch (SQLException ex) {
            showError("Erreur DB: " + ex.getMessage());
        }
    }

    @FXML
    private void handleClear() {
        tfFullName.clear();
        tfEmail.clear();
        cbRole.setValue(null);
        tvUsers.getSelectionModel().clearSelection();
    }

    private String validate(String fullName, String email, String role, Integer excludeId) {
        if (fullName.isEmpty()) return "Le nom complet est obligatoire.";
        if (email.isEmpty()) return "L'email est obligatoire.";
        if (!EMAIL_PATTERN.matcher(email).matches()) return "Format email invalide.";
        if (role == null || role.isBlank()) return "Le rôle est obligatoire.";
        if (userService.emailExists(email, excludeId)) return "Cet email existe déjà.";
        return null;
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Erreur");
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Info");
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
