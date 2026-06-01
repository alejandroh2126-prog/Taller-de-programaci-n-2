package org.example.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.entities.Students;
import org.example.services.interfaces.IStudentService;

public class StudentFormView {

    private IStudentService service;
    private Runnable onSaved;

    public StudentFormView(IStudentService service, Runnable onSaved) {
        this.service = service;
        this.onSaved = onSaved;
    }

    public void show(Stage owner) {
        Stage stage = new Stage();
        stage.initOwner(owner);
        stage.initModality(Modality.WINDOW_MODAL);
        stage.setTitle("Nuevo Estudiante");
        stage.setResizable(false);

        // Campos
        TextField txtName = new TextField();
        txtName.setPromptText("Ej: Juan Pérez");

        TextField txtCode = new TextField();
        txtCode.setPromptText("Ej: EST001");

        TextField txtNote = new TextField();
        txtNote.setPromptText("Ej: 4");

        // Botones
        Button btnSave   = new Button("💾 Guardar");
        Button btnCancel = new Button("Cancelar");

        btnCancel.setOnAction(e -> stage.close());

        btnSave.setOnAction(e -> {
            String name = txtName.getText().trim();
            String code = txtCode.getText().trim();
            String noteStr = txtNote.getText().trim();

            if (name.isEmpty() || code.isEmpty() || noteStr.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Todos los campos son obligatorios.", ButtonType.OK).showAndWait();
                return;
            }

            int note;
            try {
                note = Integer.parseInt(noteStr);
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "La nota debe ser un número entre 0 y 5.", ButtonType.OK).showAndWait();
                return;
            }

            Students s = new Students(0, name, code, note);
            service.saveService(s);

            new Alert(Alert.AlertType.INFORMATION, "Estudiante registrado correctamente.", ButtonType.OK).showAndWait();
            onSaved.run();  // refresca la tabla en MainView
            stage.close();
        });

        HBox botonesBox = new HBox(10, btnSave, btnCancel);

        // Layout con GridPane
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Nombre:"), 0, 0);
        grid.add(txtName,              1, 0);

        grid.add(new Label("Código:"), 0, 1);
        grid.add(txtCode,              1, 1);

        grid.add(new Label("Nota (0-5):"), 0, 2);
        grid.add(txtNote,                  1, 2);

        grid.add(botonesBox, 0, 3, 2, 1);

        ColumnConstraints col1 = new ColumnConstraints(100);
        ColumnConstraints col2 = new ColumnConstraints(200);
        grid.getColumnConstraints().addAll(col1, col2);

        stage.setScene(new Scene(grid));
        stage.showAndWait();
    }
}