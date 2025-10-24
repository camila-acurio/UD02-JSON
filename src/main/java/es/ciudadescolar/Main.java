package es.ciudadescolar;
import java.io.File;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import es.ciudadescolar.util.JsonManager;
import es.ciudadescolar.instituto.Alumno;


public class Main {
    private static final Logger LOG = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) 
    {

        File ficheroJsonAlumnos = new File("alumnos.json");
        File ficheroSalidaAlumnos = new File("nuevosAlumnos.json");

        //invocamos el metodo estatico para parsear
       List<Alumno> alumnosJson = JsonManager.parsearJsonAlumnos(ficheroJsonAlumnos);

       if(alumnosJson.size()>0)
       {
        // a partir de esta lista generaremos un nuevo Json con distinta estructura

        JsonManager.crearJsonAlumnos(alumnosJson, ficheroSalidaAlumnos);
       }
       else{
        LOG.warn("No se han recuperado alumnos del fichero json: "+ficheroSalidaAlumnos.getAbsolutePath());
       }
    }
}