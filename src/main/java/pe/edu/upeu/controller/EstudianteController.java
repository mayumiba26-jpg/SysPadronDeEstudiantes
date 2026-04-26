package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import pe.edu.upeu.model.Estudiante;
import pe.edu.upeu.service.EstudianteService;

public class EstudianteController {
    @FXML private TextField txtCurp, txtNombre, txtEscuela, txtTutor, txtTelefono;
    @FXML private ComboBox<String> cbNivel;
    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, String> colCurp, colNombre, colNivel;

    private EstudianteService service = new EstudianteService();

    @FXML
    public void initialize() {
        cbNivel.getItems().addAll("Primaria", "Secundaria", "Bachillerato");

        // Conectar columnas con los atributos del modelo
        colCurp.setCellValueFactory(new PropertyValueFactory<>("curp"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colNivel.setCellValueFactory(new PropertyValueFactory<>("nivelEducativo"));
    }

    @FXML
    private void accionGuardar() {
        if (txtCurp.getText().isEmpty() || txtNombre.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("CURP y Nombre son obligatorios");
            alert.show();
            return;
        }

        Estudiante nuevo = new Estudiante(
                txtCurp.getText(), txtNombre.getText(), cbNivel.getValue(),
                txtEscuela.getText(), txtTutor.getText(), txtTelefono.getText()
        );

        service.guardarEstudiante(nuevo);
        tablaEstudiantes.getItems().setAll(service.listarEstudiantes());
        limpiar();
    }

    @FXML
    private void limpiar() {
        txtCurp.clear(); txtNombre.clear(); txtEscuela.clear();
        txtTutor.clear(); txtTelefono.clear(); cbNivel.setValue(null);
    }
}
