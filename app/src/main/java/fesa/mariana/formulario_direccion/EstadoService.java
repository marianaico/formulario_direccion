package fesa.mariana.formulario_direccion.services;

import java.util.ArrayList;
import java.util.List;

public class EstadoService {

    public List<String> obtenerEstados(){

        List<String> estados = new ArrayList<>();

        estados.add("Seleccione estado");
        estados.add("Ciudad de México");
        estados.add("Estado de México");
        estados.add("Jalisco");
        estados.add("Nuevo León");
        estados.add("Puebla");
        estados.add("Querétaro");
        estados.add("Guanajuato");
        estados.add("Veracruz");
        estados.add("Yucatán");

        return estados;
    }
}