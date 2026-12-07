package com.example.exercicio5;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private EditText etNome, etTelefone;
    private ClienteDao dao;
    private ClienteAdapter adapter;

    // Aula 3: Launcher de Resultado (Declarado como campo da classe)
    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String resposta = result.getData().getStringExtra("resposta");
                    Toast.makeText(this, "Retorno: " + resposta, Toast.LENGTH_LONG).show();
                    Log.d("INTENT", "Voltou da tela 2: " + resposta);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNome = findViewById(R.id.etNome);
        etTelefone = findViewById(R.id.etTelefone);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnIrParaSegunda = findViewById(R.id.btnIrParaSegunda);
        RecyclerView rvClientes = findViewById(R.id.rvClientes);

        // Instancia o DAO (Banco de dados persistente - Aula 5)
        dao = new ClienteDao(this);

        // Configura RecyclerView (Aula 4)
        rvClientes.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(dao.listar());
        rvClientes.setAdapter(adapter);

        // Ação Salvar (Validação + Exceção + Banco - Aula 4 e 5)
        btnSalvar.setOnClickListener(v -> {
            String nome = etNome.getText().toString();
            String tel = etTelefone.getText().toString();

            try {
                ClienteValidador.validar(nome, tel); // Valida dados
                dao.adicionar(nome, tel);            // Salva no banco SQLite
                adapter.atualizar(dao.listar());     // Atualiza visualmente

                etNome.setText("");
                etTelefone.setText("");
                Toast.makeText(this, "Cliente salvo com sucesso!", Toast.LENGTH_SHORT).show();
            } catch (DadosInvalidosException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        // Ação Abrir Segunda Tela enviando dados e esperando retorno (Aula 3)
        btnIrParaSegunda.setOnClickListener(v -> {
            String nome = etNome.getText().toString().trim();
            if (nome.isEmpty()) {
                nome = "Visitante";
            }

            Intent intent = new Intent(this, SegundaActivity.class);
            intent.putExtra("nome_usuario", nome);
            launcher.launch(intent);
        });
    }
}