package sn.gestionlivres;

import sn.gestionlivres.entity.Livre;
import sn.gestionlivres.entity.TypeLivre;
import sn.gestionlivres.repository.implement.LivreRepository;
import sn.gestionlivres.repository.implement.TypeLivreRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private TextField an_input;

    @FXML
    private TextField auteur_input;

    @FXML
    private Button btadd;

    @FXML
    private Button btclear;

    @FXML
    private Button btdelete;

    @FXML
    private Button btupdate;

    @FXML
    private TextField prix_input;

    @FXML
    private TextField search_field;

    @FXML
    private TableView<Livre> tab_livre;

    @FXML
    private TableColumn<Livre, Long> col_id;
    @FXML
    private TableColumn<Livre, String> col_titre;
    @FXML
    private TableColumn<Livre, String> col_auteur;
    @FXML
    private TableColumn<Livre, Integer> col_an;
    @FXML
    private TableColumn<Livre, Double> col_prix;
    @FXML
    private TableColumn<Livre, String> col_type;

    @FXML
    private TextField titre_input;

    @FXML
    private ComboBox<TypeLivre> typeLivreCb;

    private LivreRepository livreService = new LivreRepository();
    private TypeLivreRepository typeService = new TypeLivreRepository();
    private ObservableList<Livre> livreList = FXCollections.observableArrayList();
    private FilteredList<Livre> filteredData;

    @FXML
    void addLivre(ActionEvent event) {
        if (validateFields()) {
            try {
                Livre livre = new Livre();
                livre.setTitre(titre_input.getText());
                livre.setAuteur(auteur_input.getText());
                livre.setAn(Integer.parseInt(an_input.getText()));
                livre.setPrix(Double.parseDouble(prix_input.getText()));
                livre.setTypeLivre(typeLivreCb.getSelectionModel().getSelectedItem());

                livreService.saveLivre(livre);
                loadLivres();
                clearFields();
                showAlert(Alert.AlertType.INFORMATION, "Succès", "Livre ajouté avec succès.");
            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Erreur de format", "L'année et le prix doivent être des nombres.");
            }
        }
    }

    @FXML
    void clear(ActionEvent event) {
        clearFields();
    }

    private void clearFields() {
        titre_input.clear();
        auteur_input.clear();
        an_input.clear();
        prix_input.clear();
        typeLivreCb.getSelectionModel().clearSelection();
        btadd.setDisable(false);
    }

    @FXML
    void deleteteLivre(ActionEvent event) {
        Livre selected = tab_livre.getSelectionModel().getSelectedItem();
        if (selected != null) {
            livreService.deleteLivre(selected.getId());
            loadLivres();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Livre supprimé avec succès.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Attention", "Veuillez sélectionner un livre à supprimer.");
        }
    }

    @FXML
    void updateLivre(ActionEvent event) {
        Livre selected = tab_livre.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (validateFields()) {
                try {
                    selected.setTitre(titre_input.getText());
                    selected.setAuteur(auteur_input.getText());
                    selected.setAn(Integer.parseInt(an_input.getText()));
                    selected.setPrix(Double.parseDouble(prix_input.getText()));
                    selected.setTypeLivre(typeLivreCb.getSelectionModel().getSelectedItem());

                    livreService.updateLivre(selected);
                    loadLivres();
                    clearFields();
                    showAlert(Alert.AlertType.INFORMATION, "Succès", "Livre modifié avec succès.");
                } catch (NumberFormatException e) {
                    showAlert(Alert.AlertType.ERROR, "Erreur de format",
                            "L'année et le prix doivent être des nombres.");
                }
            }
        } else {
            showAlert(Alert.AlertType.WARNING, "Attention", "Veuillez sélectionner un livre à modifier.");
        }
    }

    private boolean validateFields() {
        if (titre_input.getText().isEmpty() || auteur_input.getText().isEmpty() ||
                an_input.getText().isEmpty() || prix_input.getText().isEmpty() ||
                typeLivreCb.getSelectionModel().getSelectedItem() == null) {

            showAlert(Alert.AlertType.ERROR, "Champs vides",
                    "Veuillez remplir tous les champs et sélectionner un type.");
            return false;
        }

        try {
            int an = Integer.parseInt(an_input.getText());
            if (an < 1900 || an > 2026) {
                showAlert(Alert.AlertType.ERROR, "Année invalide",
                        "L'année doit être comprise entre 1900 et 2026.");
                return false;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur de format",
                    "L'année doit être un nombre entier valide.");
            return false;
        }

        try {
            Double.parseDouble(prix_input.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur de format",
                    "Le prix doit être un nombre valide.");
            return false;
        }

        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        col_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        col_titre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        col_auteur.setCellValueFactory(new PropertyValueFactory<>("auteur"));
        col_an.setCellValueFactory(new PropertyValueFactory<>("an"));
        col_prix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        col_type.setCellValueFactory(cellData -> {
            if (cellData.getValue().getTypeLivre() != null) {
                return new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTypeLivre().getNom());
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });

        loadLivres();
        loadTypes();

        // Gestion de la recherche
        filteredData = new FilteredList<>(livreList, p -> true);
        search_field.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(livre -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (livre.getTitre().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (livre.getAuteur().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (String.valueOf(livre.getAn()).contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });
        tab_livre.setItems(filteredData);

        // Sélection dans le tableau
        tab_livre.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                titre_input.setText(newSelection.getTitre());
                auteur_input.setText(newSelection.getAuteur());
                an_input.setText(String.valueOf(newSelection.getAn()));
                prix_input.setText(String.valueOf(newSelection.getPrix()));
                typeLivreCb.getSelectionModel().select(newSelection.getTypeLivre());
                btadd.setDisable(true);
            }
        });
    }

    private void loadLivres() {
        livreList.setAll(livreService.getLivre());
    }

    private void loadTypes() {
        typeLivreCb.setItems(FXCollections.observableArrayList(typeService.getTypeLivre()));
    }
}
