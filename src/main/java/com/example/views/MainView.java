package com.example.views;

import com.example.model.Actividad;
import com.example.model.TareaEstudio;
import com.example.model.TareaPersonal;
import com.example.service.ActividadService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.Route;

@Route("")
@CssImport("./styles.css")
public class MainView extends VerticalLayout {

    private final ActividadService actividadService;

    private final H2 tituloApp = new H2("Gestor de Actividades");
    private final TextField txtTitulo = new TextField("Título");
    private final TextField txtDescripcion = new TextField("Descripción");
    private final TextField txtDetalleExtra = new TextField("Detalle extra");
    private final TextField txtBuscar = new TextField("Buscar");

    private final ComboBox<String> cmbTipo = new ComboBox<>("Tipo de actividad");
    private final Button btnAgregar = new Button("Agregar tarea");
    private final Grid<Actividad> gridActividades = new Grid<>(Actividad.class);

    public MainView(ActividadService actividadService) {
        this.actividadService = actividadService;

        setSpacing(true);
        setPadding(true);
        addClassName("app-container");
        tituloApp.addClassName("app-title");

        txtTitulo.setPlaceholder("Título de la tarea");
        txtDescripcion.setPlaceholder("Descripción");
        txtDetalleExtra.setPlaceholder("Materia o prioridad");

        txtBuscar.setPlaceholder("Buscar por título...");
        txtBuscar.setValueChangeMode(ValueChangeMode.EAGER);
        txtBuscar.addClassName("search-input");
        txtBuscar.addValueChangeListener(event ->
                gridActividades.setItems(actividadService.buscarPorTitulo(event.getValue()))
        );

        cmbTipo.setItems("Estudio", "Personal");
        cmbTipo.addValueChangeListener(event -> actualizarCampoDetalle(event.getValue()));
        cmbTipo.setValue("Estudio");
        actualizarCampoDetalle(cmbTipo.getValue());

        btnAgregar.addClassName("btn-primary");
        btnAgregar.addClickListener(event -> {
            String titulo = txtTitulo.getValue();
            String descripcion = txtDescripcion.getValue();
            String detalleExtra = txtDetalleExtra.getValue();
            String tipo = cmbTipo.getValue();

            if (titulo == null || titulo.trim().isEmpty()
                    || descripcion == null || descripcion.trim().isEmpty()
                    || detalleExtra == null || detalleExtra.trim().isEmpty()) {
                Notification.show("Completa todos los campos antes de agregar");
                return;
            }

            Actividad nuevaActividad;
            if ("Personal".equals(tipo)) {
                nuevaActividad = new TareaPersonal(titulo.trim(), descripcion.trim(), detalleExtra.trim());
            } else {
                nuevaActividad = new TareaEstudio(titulo.trim(), descripcion.trim(), detalleExtra.trim());
            }

            actividadService.agregarActividad(nuevaActividad);
            gridActividades.setItems(actividadService.buscarPorTitulo(txtBuscar.getValue()));

            txtTitulo.clear();
            txtDescripcion.clear();
            txtDetalleExtra.clear();
            Notification.show("Tarea agregada con éxito");
        });

        HorizontalLayout formLayout = new HorizontalLayout(
                txtTitulo, txtDescripcion, cmbTipo, txtDetalleExtra, btnAgregar
        );
        formLayout.addClassName("task-form");
        formLayout.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
        formLayout.setFlexGrow(1, txtTitulo, txtDescripcion, txtDetalleExtra);

        gridActividades.addClassName("task-grid");
        configurarGrid();

        add(tituloApp, formLayout, txtBuscar, gridActividades);
    }

    private void configurarGrid() {
        gridActividades.removeAllColumns();
        gridActividades.addColumn(Actividad::getTitulo).setHeader("Título");
        gridActividades.addColumn(Actividad::getDescripcion).setHeader("Descripción");
        gridActividades.addColumn(Actividad::obtenerResumen).setHeader("Resumen");
        gridActividades.addColumn(actividad -> actividad.estaCompletada() ? "Completada" : "Pendiente")
                .setHeader("Estado");

        gridActividades.addComponentColumn(actividad -> {
            Button btnCompletar = new Button("Completar");
            btnCompletar.setEnabled(!actividad.estaCompletada());
            btnCompletar.addClickListener(e -> {
                actividad.marcarComoCompletada();
                gridActividades.setItems(actividadService.buscarPorTitulo(txtBuscar.getValue()));
                Notification.show("Tarea marcada como completada");
            });
            return btnCompletar;
        }).setHeader("Acción");

        gridActividades.setItems(actividadService.listarActividades());
    }

    private void actualizarCampoDetalle(String tipo) {
        if ("Personal".equals(tipo)) {
            txtDetalleExtra.setLabel("Prioridad");
            txtDetalleExtra.setPlaceholder("Ej. Alta, Media, Baja");
        } else {
            txtDetalleExtra.setLabel("Materia");
            txtDetalleExtra.setPlaceholder("Ej. Java, Inglés, BD");
        }
    }
}