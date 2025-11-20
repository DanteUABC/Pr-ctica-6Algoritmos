package ordenamiento;

import java.util.Arrays;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import java.util.ArrayList;
import java.util.List;

public class OrdenamientoGUIController {

    
    @FXML
    private BarChart<String, Number> climasGraficas;

    @FXML
    private ChoiceBox<String> columnaComboBox;

    @FXML
    private TextArea desempenoTextArea;

    @FXML
    private Button graficarBoton;

    @FXML
    private ChoiceBox<String> ordenamientoComboBox;

    private LectorCSV lector = new LectorCSV();
    
    private MetodosOrdenamiento metodos = new MetodosOrdenamiento();
    
    private final String RUTA_ARCHIVO = "weatherHistory.csv"; 

    @FXML
    public void initialize() {
        lector.leerArchivo(RUTA_ARCHIVO);

        columnaComboBox.setItems(FXCollections.observableArrayList(
                "Temperatura",
                "Temperatura aparente",
                "Humedad",
                "Velocidad del viento",
                "Rumbo del viento",
                "Visibilidad",
                "Presión atmosférica"
        ));
        columnaComboBox.setValue("Temperatura"); 

        ordenamientoComboBox.setItems(FXCollections.observableArrayList
        (
                "Quick Sort",
                "Merge Sort",
                "Shell Sort",
                "Selection Sort",
                "Radix Sort",
                "sort()",
                "Parallel Sort"
        ));
        ordenamientoComboBox.setValue("Quick Sort");
    }

    @FXML
    private void handleGraficarBoton(ActionEvent event) {
        String colSeleccionada = columnaComboBox.getValue();
        String sortSeleccionado = ordenamientoComboBox.getValue();

        if (colSeleccionada == null) {
            desempenoTextArea.setText("Por favor, seleccione una columna.");
            return;
        }

        List<Double> datosOriginales = obtenerDatosDeColumna(colSeleccionada);
        if (datosOriginales.isEmpty()) {
            desempenoTextArea.setText("No se encontraron datos para: " + colSeleccionada);
            return;
        }
        
        float[] datosBase = listDoubleToFloatArray(datosOriginales);
        int n = datosBase.length;

        StringBuilder sb = new StringBuilder();
        sb.append("--- Tiempos de Ejecución ---\n");
        
        float[] arrayParaGraficar = null;
        
        double duracionMenor = Double.MAX_VALUE;
        String nombreGanador = "";

        long startTime, endTime;
        double duracion;

        float[] arraySort = Arrays.copyOf(datosBase, n);
        Arrays.sort(Arrays.copyOf(arraySort, n));
        startTime = System.nanoTime();
        Arrays.sort(arraySort);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("sort(): \t\t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "sort()"; }
        if ("sort()".equals(sortSeleccionado)) { arrayParaGraficar = arraySort; }

        float[] arrayParallel = Arrays.copyOf(datosBase, n);
        startTime = System.nanoTime();
        Arrays.parallelSort(arrayParallel);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("Parallel Sort: \t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "Parallel Sort"; }
        if ("Parallel Sort".equals(sortSeleccionado)) { arrayParaGraficar = arrayParallel; }
        
        float[] arrayQuick = Arrays.copyOf(datosBase, n);
        startTime = System.nanoTime();
        metodos.quickSort(arrayQuick, 0, n);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("Quick Sort: \t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "Quick Sort"; }
        if ("Quick Sort".equals(sortSeleccionado)) { arrayParaGraficar = arrayQuick; }

        float[] arrayMerge = Arrays.copyOf(datosBase, n);
        startTime = System.nanoTime();
        metodos.mergeSort(arrayMerge, n);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("Merge Sort: \t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "Merge Sort"; }
        if ("Merge Sort".equals(sortSeleccionado)) { arrayParaGraficar = arrayMerge; }

        float[] arrayShell = Arrays.copyOf(datosBase, n);
        startTime = System.nanoTime();
        metodos.shellSort(arrayShell, n);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("Shell Sort: \t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "Shell Sort"; }
        if ("Shell Sort".equals(sortSeleccionado)) { arrayParaGraficar = arrayShell; }

        float[] arraySelection = Arrays.copyOf(datosBase, n);
        startTime = System.nanoTime();
        metodos.selectionSort(arraySelection, n);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("Selection Sort: \t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "Selection Sort"; }
        if ("Selection Sort".equals(sortSeleccionado)) { arrayParaGraficar = arraySelection; }

        float[] arrayRadix = Arrays.copyOf(datosBase, n);
        startTime = System.nanoTime();
        metodos.radixSort(arrayRadix);
        endTime = System.nanoTime();
        duracion = (endTime - startTime) / 1000000000.0;
        sb.append(String.format("Radix Sort: \t%.6f segundos.\n", duracion));
        if (duracion < duracionMenor) { duracionMenor = duracion; nombreGanador = "Radix Sort"; }
        if ("Radix Sort".equals(sortSeleccionado)) { arrayParaGraficar = arrayRadix; }

        
        
        sb.append(String.format("\n%s es el más rápido.", nombreGanador, duracionMenor));
            
        desempenoTextArea.setText(sb.toString());
        
        if (arrayParaGraficar != null) 
        {
            List<Double> datosOrdenados = floatArrayToListDouble(arrayParaGraficar);
            actualizarGrafica(datosOrdenados, sortSeleccionado);
        }
    }
    
    private List<Double> obtenerDatosDeColumna(String nombreColumna) 
    {
        switch (nombreColumna) {
            case "Temperatura":
                return new ArrayList<>(lector.temperatures);
            case "Temperatura aparente":
                return new ArrayList<>(lector.apparentTemperatures);
            case "Humedad":
                return new ArrayList<>(lector.humidities);
            case "Velocidad del viento":
                return new ArrayList<>(lector.windSpeeds);
            case "Rumbo del viento":
                return new ArrayList<>(lector.windBearings);
            case "Visibilidad":
                return new ArrayList<>(lector.visibilities);
            case "Presión atmosférica":
                return new ArrayList<>(lector.pressures);
            default:
                return new ArrayList<>(); 
        }
    }

    private void actualizarGrafica(List<Double> datos, String nombreSerie) {
        climasGraficas.getData().clear(); 
        climasGraficas.setAnimated(false); 

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(nombreSerie);


        for (int i = 0; i < datos.size(); i += 965) {
            series.getData().add(new XYChart.Data<>(String.valueOf(i), datos.get(i)));
        }

        climasGraficas.getData().add(series);
    }

    private float[] listDoubleToFloatArray(List<Double> list) {
        if (list == null) {
            return new float[0];
        }
        float[] array = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            array[i] = list.get(i).floatValue(); 
        }
        return array;
    }
    
    private List<Double> floatArrayToListDouble(float[] array) {
        if (array == null) {
            return new ArrayList<>();
        }
        List<Double> list = new ArrayList<>(array.length);
        for (float val : array) {
            list.add((double) val); 
        }
        return list;
    }
}