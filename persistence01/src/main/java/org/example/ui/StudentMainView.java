package org.example.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.entities.Students;
import org.example.services.impl.StudentServicesImpl;
import org.example.services.interfaces.IStudentService;

public class StudentMainView {

    private IStudentService service = new StudentServicesImpl();
    private ObservableList<Students> listDates;
    private TableView<Students> tabla;

    public void launcView(Stage stage) {
        stage.setTitle("CRUD Estudiantes - JavaFX");

        // --- Tabla ---
        tabla = new TableView<>();

        TableColumn<Students, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Students, String> colName = new TableColumn<>("Nombre");
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Students, String> colCode = new TableColumn<>("Código");
        colCode.setCellValueFactory(new PropertyValueFactory<>("code"));

        TableColumn<Students, Integer> colNote = new TableColumn<>("Nota");
        colNote.setCellValueFactory(new PropertyValueFactory<>("note"));

        tabla.getColumns().addAll(colId, colName, colCode, colNote);

        listDates = FXCollections.observableArrayList(service.listAllServices());
        tabla.setItems(listDates);

        // --- Botones ---
        Button btnNew    = new Button("➕ Nuevo");
        Button btnDelete = new Button("🗑️ Eliminar");

        btnNew.setOnAction(e -> {
            StudentFormView form = new StudentFormView(service, this::refreshTable);
            form.show(stage);
        });

        btnDelete.setOnAction(e -> {
            Students seleccionado = tabla.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                showAlert("Selecciona un estudiante para eliminar.");
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "¿Eliminar a " + seleccionado.getName() + "?",
                    ButtonType.YES, ButtonType.NO);

            confirm.showAndWait().ifPresent(resp -> {
                if (resp == ButtonType.YES) {
                    boolean result = service.deleteByCode(seleccionado.getCode());
                    if (result) showInfo("Se ha borrado correctamente.");
                    refreshTable();
                }
            });
        });

        HBox barraBotons = new HBox(10, btnNew, btnDelete);
        barraBotons.setAlignment(Pos.CENTER_LEFT);
        barraBotons.setPadding(new Insets(10));

        VBox root = new VBox(10, barraBotons, tabla);
        VBox.setVgrow(tabla, Priority.ALWAYS);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 600, 420);
        stage.setScene(scene);
        stage.show();
    }

    private void refreshTable() {
        listDates.setAll(service.listAllServices());
    }

    private void showAlert(String mensaje) {
        new Alert(Alert.AlertType.WARNING, mensaje, ButtonType.OK).showAndWait();
    }

    private void showInfo(String mensaje) {
        new Alert(Alert.AlertType.INFORMATION, mensaje, ButtonType.OK).showAndWait();
    }
}