package fesa.mariana.formulario_direccion;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import fesa.mariana.formulario_direccion.models.DireccionModel;
import fesa.mariana.formulario_direccion.services.DireccionService;
import fesa.mariana.formulario_direccion.services.EstadoService;

public class MainActivity extends AppCompatActivity {

    Spinner spEstado;
    EditText etMunicipio, etColonia, etCalleNumero, etReferencia;
    Button btnGuardar;

    EstadoService estadoService = new EstadoService();
    DireccionService direccionService = new DireccionService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spEstado = findViewById(R.id.spEstado);
        etMunicipio = findViewById(R.id.etMunicipio);
        etColonia = findViewById(R.id.etColonia);
        etCalleNumero = findViewById(R.id.etCalleNumero);
        etReferencia = findViewById(R.id.etReferencia);
        btnGuardar = findViewById(R.id.btnGuardar);

        cargarEstados();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DireccionModel direccion = new DireccionModel(
                        spEstado.getSelectedItem().toString(),
                        etMunicipio.getText().toString(),
                        etColonia.getText().toString(),
                        etCalleNumero.getText().toString(),
                        etReferencia.getText().toString()
                );

                direccionService.guardarDireccion(direccion);
            }
        });

    }

    private void cargarEstados(){

        List<String> estados = estadoService.obtenerEstados();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                estados
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spEstado.setAdapter(adapter);
    }
}