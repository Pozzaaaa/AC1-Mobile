package com.example.ac1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.viewmodel.CreationExtras;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button bntSalvar;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);


        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText editlivro = findViewById(R.id.editTextLivro);
        EditText editautor = findViewById(R.id.editTextautor);
        TextView resultado= findViewById(R.id.textResultado);
        bntSalvar = findViewById(R.id.Salvar);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        CheckBox Teste = findViewById(R.id.checkBox);
        Teste.setOnCheckedChangeListener((buttonView, isChecked) -> {
        });
        // Evento do botão
        bntSalvar.setOnClickListener(v -> {
            String livro = editlivro.getText().toString().trim();
            String autor = editautor.getText().toString().trim();

            if (!livro.isEmpty() && !autor.isEmpty()) {
                resultado.setText("Livro: " + livro + "\nAutor: " + autor);
            }


        });


    }
}