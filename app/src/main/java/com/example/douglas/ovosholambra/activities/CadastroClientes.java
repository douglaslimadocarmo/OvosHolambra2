package com.example.douglas.ovosholambra.activities;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AlertDialog;
import android.view.View;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.douglas.ovosholambra.helper.*;
import com.example.douglas.ovosholambra.entidades.*;
import com.example.douglas.ovosholambra.R;

import java.util.ArrayList;
import java.util.Arrays;

public class CadastroClientes extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener, View.OnClickListener {

    DatabaseHelper db = new DatabaseHelper(this);

    Button buttonCadastrarCliente;
    Button buttonAdicionarProduto;

    EditText editTextNomeCliente;
    EditText editTextRazaoSocial;
    EditText editTextCnpj_cpf;
    EditText editTextEndereco;
    EditText editTextTelefone;

    TextView textViewProdutos;

    ArrayList<Integer> arrayProdutosSelecionados = new ArrayList<>();
    ArrayList<String> arrayProdutosBanco = new ArrayList<>();
    ArrayList<String> arrayProdutos = new ArrayList<>();

    String[] produtos;

    boolean[] checkboxes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_clientes);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        editTextNomeCliente = (EditText) findViewById(R.id.editTextNomeCliente);
        editTextRazaoSocial = (EditText) findViewById(R.id.editTextRazaoSocial);
        editTextCnpj_cpf = (EditText) findViewById(R.id.editTextCnpj_cpf);
        editTextEndereco = (EditText) findViewById(R.id.editTextEndereco);
        editTextTelefone = (EditText) findViewById(R.id.editTextTelefone);

        buttonCadastrarCliente = (Button) findViewById(R.id.buttonCadastrarCliente);
        buttonCadastrarCliente.setOnClickListener(this);
        buttonAdicionarProduto = (Button) findViewById(R.id.buttonAdicionarProduto);
        buttonAdicionarProduto.setOnClickListener(this);

        textViewProdutos = (TextView) findViewById(R.id.textViewProdutos);

        arrayProdutosBanco = db.listarProdutos();
        Object[] object = arrayProdutosBanco.toArray();
        produtos = Arrays.copyOf(object, object.length, String[].class);

        checkboxes = new boolean[arrayProdutosBanco.size()];
    }

    @Override
    public void onClick(View v) {

        if(v.getId() == R.id.buttonAdicionarProduto){

            AlertDialog.Builder dialog = new AlertDialog.Builder(CadastroClientes.this);

            dialog.setTitle("Selecionar Produtos");

            dialog.setMultiChoiceItems(produtos, checkboxes, new DialogInterface.OnMultiChoiceClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                    if (isChecked) {
                        //Se o usuario marcou o item, adiciona ele na lista de selecionados
                        arrayProdutosSelecionados.add(which);
                    }
                    else if (arrayProdutosSelecionados.contains(which)) {
                        //Senao, se o item ja esta no array, remove ele
                        arrayProdutosSelecionados.remove(Integer.valueOf(which));
                    }
                }
            });
            dialog.setCancelable(false);
            dialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String item = "";
                    arrayProdutos.clear();
                    for(int i = 0; i < arrayProdutosSelecionados.size(); i++){
                        item = item + produtos[arrayProdutosSelecionados.get(i)];
                        arrayProdutos.add(produtos[arrayProdutosSelecionados.get(i)]);
                        if(i != arrayProdutosSelecionados.size() - 1) {
                            item = item + ", ";
                        }
                    }
                    textViewProdutos.setText(item);
                }
            });
            dialog.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                }
            });
            dialog.setNeutralButton("Limpar", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    for(int i = 0; i < checkboxes.length; i++){
                        checkboxes[i] = false;
                        arrayProdutosSelecionados.clear();
                        arrayProdutos.clear();
                        textViewProdutos.setText("");
                    }
                }
            });

            AlertDialog alert = dialog.create();
            alert.show();
        }

        if(v.getId() == R.id.buttonCadastrarCliente){
            String nomeCliente = editTextNomeCliente.getText().toString();
            String razaoSocial = editTextRazaoSocial.getText().toString();
            String cnpjCpf = editTextCnpj_cpf.getText().toString();
            String endereco = editTextEndereco.getText().toString();
            String telefone = editTextTelefone.getText().toString();

            if (nomeCliente.isEmpty()) {
                editTextNomeCliente.setError("Este campo é obrigatório");
            }
            if (razaoSocial.isEmpty()) {
                editTextRazaoSocial.setError("Este campo é obrigatório");
            }
            if (cnpjCpf.isEmpty()) {
                editTextCnpj_cpf.setError("Este campo é obrigatório");
            }
            if (endereco.isEmpty()) {
                editTextEndereco.setError("Este campo é obrigatório");
            }
            if (telefone.isEmpty()) {
                editTextTelefone.setError("Este campo é obrigatório");
            }
            if(arrayProdutos.isEmpty()){
                Toast.makeText(CadastroClientes.this, "Selecione o(s) Produtos(s)", Toast.LENGTH_LONG).show();
            }
            if(!nomeCliente.isEmpty() && !razaoSocial.isEmpty() && !cnpjCpf.isEmpty() && !endereco.isEmpty() && !telefone.isEmpty()){
                db.cadastrarCliente(new Cliente(nomeCliente, razaoSocial, Integer.parseInt(cnpjCpf), endereco, Integer.parseInt(telefone)), arrayProdutos);

                Toast.makeText(CadastroClientes.this,"Cadastrado com Sucesso", Toast.LENGTH_LONG).show();
                db.closeDB();
                finish();
            }
        }
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.cadastro_clientes, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_camera) {
            // Handle the camera action
        } else if (id == R.id.nav_gallery) {

        } else if (id == R.id.nav_slideshow) {

        } else if (id == R.id.nav_manage) {

        } else if (id == R.id.nav_share) {

        } else if (id == R.id.nav_send) {

        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

}
