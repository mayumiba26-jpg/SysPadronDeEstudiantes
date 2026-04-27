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

        // ESTO AGREGA: Al hacer clic en la tabla, los datos suben a los cuadros de texto
        tablaEstudiantes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCurp.setText(newSelection.getCurp());
                txtNombre.setText(newSelection.getNombreCompleto());
                cbNivel.setValue(newSelection.getNivelEducativo());
                txtEscuela.setText(newSelection.getEscuelaProcedencia());
                txtTutor.setText(newSelection.getNombreTutor());
                txtTelefono.setText(newSelection.getTelefonoTutor());
            }
        });
    }

    @FXML
    private void accionGuardar() {
        if (txtCurp.getText().isEmpty() || txtNombre.getText().isEmpty()) {
            mostrarAlerta("Error", "CURP y Nombre son obligatorios");
            return;
        }

        Estudiante nuevo = new Estudiante(
                txtCurp.getText(), txtNombre.getText(), cbNivel.getValue(),
                txtEscuela.getText(), txtTutor.getText(), txtTelefono.getText()
        );

        service.guardarEstudiante(nuevo);
        actualizarTabla();
        limpiar();
    }

    // ESTO AGREGA: Lógica para el botón azul de Actualizar
    @FXML
    private void handleActualizar() {
        Estudiante seleccionado = tablaEstudiantes.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            seleccionado.setNombreCompleto(txtNombre.getText());
            seleccionado.setNivelEducativo(cbNivel.getValue());
            seleccionado.setEscuelaProcedencia(txtEscuela.getText());
            seleccionado.setNombreTutor(txtTutor.getText());
            seleccionado.setTelefonoTutor(txtTelefono.getText());

            tablaEstudiantes.refresh();
            limpiar();
            mostrarAlerta("Éxito", "Estudiante actualizado correctamente");
        } else {
            mostrarAlerta("Aviso", "Selecciona un estudiante de la tabla");
        }
    }

    @FXML
    private void limpiar() {
        txtCurp.clear(); txtNombre.clear(); txtEscuela.clear();
        txtTutor.clear(); txtTelefono.clear(); cbNivel.setValue(null);
        tablaEstudiantes.getSelectionModel().clearSelection();
    }

    private void actualizarTabla() {
        tablaEstudiantes.getItems().setAll(service.listarEstudiantes());
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.show();
    }
}
