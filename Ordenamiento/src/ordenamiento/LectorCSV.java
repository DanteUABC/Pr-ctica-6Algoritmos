package ordenamiento;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorCSV {

    public List<Double> temperatures = new ArrayList<>();
    public List<Double> apparentTemperatures = new ArrayList<>();
    public List<Double> humidities = new ArrayList<>();
    public List<Double> windSpeeds = new ArrayList<>();
    public List<Double> windBearings = new ArrayList<>();
    public List<Double> visibilities = new ArrayList<>();
    public List<Double> pressures = new ArrayList<>();

    private static final int TEMP_ID = 3;
    private static final int APP_TEMP_ID = 4;
    private static final int HUMIDITY_ID = 5;
    private static final int WIND_SPEED_ID = 6;
    private static final int WIND_BEARING_ID = 7;
    private static final int VISIBILITY_ID = 8;
    private static final int PRESSURE_ID = 10;
    
    private static final String DELIMITER = ",";

    public void leerArchivo(String rutaArchivo) 
    {
        String linea = "";
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) 
        {
            br.readLine(); 
            while ((linea = br.readLine()) != null) 
            {
                if (linea.trim().isEmpty())
                    continue;

                String[] columnas = linea.split(DELIMITER);
                temperatures.add(Double.parseDouble(columnas[TEMP_ID]));
                apparentTemperatures.add(Double.parseDouble(columnas[APP_TEMP_ID]));
                humidities.add(Double.parseDouble(columnas[HUMIDITY_ID]));
                windSpeeds.add(Double.parseDouble(columnas[WIND_SPEED_ID]));
                windBearings.add(Double.parseDouble(columnas[WIND_BEARING_ID]));
                visibilities.add(Double.parseDouble(columnas[VISIBILITY_ID]));
                pressures.add(Double.parseDouble(columnas[PRESSURE_ID])); 
            }

        } 
        catch (FileNotFoundException e) 
        {
            System.err.println("No se pudo encontrar el archivo.");
        } 
        catch (IOException e) 
        {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
