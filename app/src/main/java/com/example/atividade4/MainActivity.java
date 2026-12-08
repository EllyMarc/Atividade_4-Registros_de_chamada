package com.example.atividade4;
import androidx.appcompat.app.AppCompatDelegate;
import android.app.role.RoleManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerContatos;
    private DbHelper dbHelper;
    private RecyclerAdapter adapter;
    private ArrayList<ChamadaRecebida> listaChamadas;

    private static final int CODIGO_AUTORIZACAO = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        setContentView(R.layout.activity_main);

        recyclerContatos = findViewById(R.id.recycler_contatos);

        dbHelper = new DbHelper(this);

        listaChamadas = new ArrayList<>();

        recyclerContatos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new RecyclerAdapter(
                listaChamadas,
                new RecyclerAdapter.OnItemClickListener() {

                    @Override
                    public void onEditar(ChamadaRecebida chamada) {
                        editarContato(chamada);
                    }

                    @Override
                    public void onExcluir(ChamadaRecebida chamada) {
                        excluirContato(chamada);
                    }
                }
        );

        recyclerContatos.setAdapter(adapter);

        carregarContatos();

        solicitarAutorizacao();
    }

    private void solicitarAutorizacao() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            RoleManager roleManager = getSystemService(RoleManager.class);

            if (roleManager != null &&
                    !roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)) {

                Intent intent = roleManager.createRequestRoleIntent(
                        RoleManager.ROLE_CALL_SCREENING
                );

                startActivityForResult(intent, CODIGO_AUTORIZACAO);
            }

        } else {

            Toast.makeText(
                    this,
                    "Identificação de chamadas não disponível nesta versão.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CODIGO_AUTORIZACAO) {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

                RoleManager roleManager = getSystemService(RoleManager.class);

                if (roleManager != null &&
                        roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)) {

                    Toast.makeText(
                            this,
                            "Autorização concedida!",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    Toast.makeText(
                            this,
                            "Autorização não concedida.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarContatos();
    }

    private void carregarContatos() {
        listaChamadas = dbHelper.getTodasChamadas();
        adapter.atualizarLista(listaChamadas);
    }

    private void editarContato(ChamadaRecebida chamada) {

        EditText campoNome = new EditText(this);
        campoNome.setText(chamada.getNome());
        campoNome.setHint("Digite o nome do contato");

        AlertDialog.Builder dialogo = new AlertDialog.Builder(this);

        dialogo.setTitle("Editar contato");
        dialogo.setView(campoNome);

        dialogo.setPositiveButton("Salvar",
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        String novoNome = campoNome.getText().toString().trim();

                        if (!novoNome.isEmpty()) {

                            dbHelper.updateNome(
                                    chamada.getId(),
                                    novoNome
                            );

                            carregarContatos();

                            Toast.makeText(
                                    MainActivity.this,
                                    "Contato atualizado!",
                                    Toast.LENGTH_SHORT
                            ).show();

                        } else {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Digite um nome.",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                });

        dialogo.setNegativeButton("Cancelar", null);

        dialogo.show();
    }

    private void excluirContato(ChamadaRecebida chamada) {

        AlertDialog.Builder dialogo = new AlertDialog.Builder(this);

        dialogo.setTitle("Excluir contato");
        dialogo.setMessage("Deseja realmente excluir este contato?");

        dialogo.setPositiveButton("Excluir",
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        dbHelper.deleteChamada(chamada.getId());

                        carregarContatos();

                        Toast.makeText(
                                MainActivity.this,
                                "Contato excluído!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });

        dialogo.setNegativeButton("Cancelar", null);

        dialogo.show();
    }
}