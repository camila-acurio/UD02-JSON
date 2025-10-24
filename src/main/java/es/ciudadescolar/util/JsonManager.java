package es.ciudadescolar.util;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import es.ciudadescolar.instituto.Alumno;

public class JsonManager 
{
    //añadir logs
    private static final Logger LOG = LoggerFactory.getLogger(JsonManager.class);

    private static ObjectMapper mapper = new ObjectMapper();

    public static List<Alumno> parsearJsonAlumnos (File ficheroJson)
    {
        List<Alumno> listaAlumnos = new ArrayList<Alumno>();

        if(!ficheroJson.exists())
        {
            LOG.warn("El fichero Json no existe "+ficheroJson.getAbsolutePath());
        }
        if(!ficheroJson.canRead())
        {
            LOG.warn("El fichero Json no es legible "+ficheroJson.getAbsolutePath());
        }

        JsonNode nodoRaiz = null;
        JsonNode nodoAlumnos = null;
        // recuperaremos el nodo raiz a través de nuestro mapper
        try 
        {
            nodoRaiz = mapper.readTree(ficheroJson);

            // si es un objeto 
            if(nodoRaiz.isObject())
            {
                
                LOG.info("centro: "+nodoRaiz.get("centro").asText());
                LOG.info("codigo: "+ nodoRaiz.get("codigo").asInt());
                LOG.info("curso: "+ nodoRaiz.get("curso").asInt());


                nodoAlumnos = nodoRaiz.get("alumnos");
                if(nodoAlumnos.isArray())
                {
                    Alumno alumno = null;
                    for(JsonNode al: nodoAlumnos)
                    {
                        //instancia alumno
                        alumno = new Alumno();
                        alumno.setExpediente(al.get("expediente").asText());
                        alumno.setEdad(Integer.valueOf(al.get("edad").asInt()));
                        alumno.setNombre(al.get("nombre").asText());

                        listaAlumnos.add(alumno);
                    }
                }
            }


        } catch (IOException e) 
        {

            LOG.error("Error durante el parseo del Json "+ e.getMessage());
        }


        return listaAlumnos;
    }


    public static void crearJsonAlumnos(List<Alumno> alumnos, File ficherosSalidaJson)
    {
        /* 
        //opción 1: creacióon dinámica del fichero Json

        ArrayNode arrayAlumnos = mapper.createArrayNode();
        // en este array node metere una serie de nodos alumno
        ObjectNode nodoAlumno = null;

        if((alumnos != null) && (alumnos.isEmpty()))
        {
            for(Alumno al: alumnos)
            {
                
                nodoAlumno = mapper.createObjectNode();
                nodoAlumno.put("nombre", al.getNombre());
                nodoAlumno.put("expediente", al.getExpediente());
                nodoAlumno.put("edad", al.getEdad().intValue());

                // añado al array de alumnos
                arrayAlumnos.add(nodoAlumno);
                //solo tengo que pintar al fichero json esta estructura


            }
            // este metodo nos pintara la estructura de json
            try {
                mapper.writerWithDefaultPrettyPrinter().writeValue(ficherosSalidaJson, arrayAlumnos);
            } catch (StreamWriteException e) {
                LOG.error("Error durante la escritura JSON "+e.getMessage());
            } catch (DatabindException e) {
                LOG.error("Error durante la escritura JSON "+e.getMessage());
            } catch (IOException e) {
                LOG.error("Error durante la escritura JSON "+e.getMessage());
            }
        }
          */
        //opción 2: serialización Jackson

        try {
            // en vez de pasar el json hemos pasado la lista como parametro
            mapper.writerWithDefaultPrettyPrinter().writeValue(ficherosSalidaJson, alumnos);
        } catch (StreamWriteException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (DatabindException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }


    }

}
