package fesa.mariana.formulario_direccion.services;

import android.util.Log;

import fesa.mariana.formulario_direccion.models.DireccionModel;

public class DireccionService {

    public void guardarDireccion(DireccionModel direccion){

        Log.d("DireccionGuardada",
                "Estado: " + direccion.getEstado() +
                        " Municipio: " + direccion.getMunicipio() +
                        " Colonia: " + direccion.getColonia() +
                        " Calle: " + direccion.getCalleNumero() +
                        " Referencia: " + direccion.getReferencia());
    }
}