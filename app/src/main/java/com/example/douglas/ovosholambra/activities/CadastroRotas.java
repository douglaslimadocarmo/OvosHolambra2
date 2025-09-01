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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.douglas.ovosholambra.helper.*;
import com.example.douglas.ovosholambra.entidades.*;
import com.example.douglas.ovosholambra.R;

import java.util.ArrayList;
import java.util.Arrays;

public class CadastroRotas extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener, View.OnClickListener {

    DatabaseHelper db = new DatabaseHelper(this);

    EditText editTextNomeRota;

    TextView textViewDias;
    TextView textViewClientes;

    ArrayList<String> arrayUsuarios = new ArrayList<>();
    ArrayList<String> arrayDiasBanco = new ArrayList<>();
    ArrayList<String> arrayDias = new ArrayList<>();
    ArrayList<String> arrayClientesBanco = new ArrayList<>();
    ArrayList<String> arrayClientes = new ArrayList<>();

    ArrayList<Integer> arrayDiasSelecionados = new ArrayList<>();
    ArrayList<Integer> arrayClientesSelecionados = new ArrayList<>();

    String[] dias;
    String[] clientes;

    Button buttonCadastarRota;
    Button buttonAdicionarDia;
    Button buttonAdicionarCliente;

    Spinner spinnerUsuariosRota;

    boolean[] checkboxesDias;
    boolean[] checkboxesClientes;

    String usuario = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_rotas);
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

        editTextNomeRota = (EditText) findViewById(R.id.editTextNomeRota);

        spinnerUsuariosRota = (Spinner) findViewById(R.id.spinnerUsuariosRota);

        arrayUsuarios.add(0, "Selecione o Usuário");
        arrayUsuarios.addAll(db.listarUsuarios());

        ArrayAdapter adapter = new ArrayAdapter<String>(this, R.layout.support_simple_spinner_dropdown_item, arrayUsuarios);
        spinnerUsuariosRota.setAdapter(adapter);
        spinnerUsuariosRota.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if(parent.getItemAtPosition(position).equals("Selecione o Usuário")){
                    usuario = "";
                }else{
                    usuario = parent.getItemAtPosition(position).toString();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        textViewDias = (TextView) findViewById(R.id.textViewDias);
        textViewClientes = (TextView) findViewById(R.id.textViewClientes);

        arrayDiasBanco = db.listarDias_Semana();
        Object[] object = arrayDiasBanco.toArray();
        dias = Arrays.copyOf(object, object.length, String[].class);

        arrayClientesBanco = db.listarClientes();
        object = arrayClientesBanco.toArray();
        clientes = Arrays.copyOf(object, object.length, String[].class);

        checkboxesDias = new boolean[dias.length];
        checkboxesClientes = new boolean[arrayClientes.size()];

        buttonAdicionarDia = (Button) findViewById(R.id.buttonAdicionarDia);
        buttonAdicionarDia.setOnClickListener(this);
        buttonAdicionarCliente = (Button) findViewById(R.id.buttonAdicionarCliente);
        buttonAdicionarCliente.setOnClickListener(this);
        buttonCadastarRota = (Button) findViewById(R.id.buttonCadastrarRota);
        buttonCadastarRota.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        if(v.getId() == R.id.buttonAdicionarDia){

            AlertDialog.Builder dialog = new AlertDialog.Builder(CadastroRotas.this);

            dialog.setTitle("Selecionar Dia(s)");

            dialog.setMultiChoiceItems(dias, checkboxesDias, new DialogInterface.OnMultiChoiceClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                    if (isChecked) {
                        //Se o usuario marcou o item, adiciona ele na lista de selecionados
                        arrayDiasSelecionados.add(which);
                    }
                    else if (arrayDiasSelecionados.contains(which)) {
                        //Senao, se o item ja esta no array, remove ele
                        arrayDiasSelecionados.remove(Integer.valueOf(which));
                    }
                }
            });
            dialog.setCancelable(false);
            dialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String item = "";
                    arrayDias.clear();
                    for(int i = 0; i < arrayDiasSelecionados.size(); i++){
                        item = item + dias[arrayDiasSelecionados.get(i)];
                        arrayDias.add(dias[arrayDiasSelecionados.get(i)]);
                        if(i != arrayDiasSelecionados.size() - 1) {
                            item = item + ", ";
                        }
                    }
                    textViewDias.setText(item);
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
                    for(int i = 0; i < checkboxesDias.length; i++){
                        checkboxesDias[i] = false;
                        arrayDiasSelecionados.clear();
                        arrayDias.clear();
                        textViewDias.setText("");
                    }
                }
            });

            AlertDialog alert = dialog.create();
            alert.show();
        }

        if(v.getId() == R.id.buttonAdicionarCliente){

            AlertDialog.Builder dialog = new AlertDialog.Builder(CadastroRotas.this);

            dialog.setTitle("Selecionar Cliente(s)");

            dialog.setMultiChoiceItems(clientes, checkboxesClientes, new DialogInterface.OnMultiChoiceClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                    if (isChecked) {
                        //Se o usuario marcou o item, adiciona ele na lista de selecionados
                        arrayClientesSelecionados.add(which);
                    }
                    else if (arrayClientesSelecionados.contains(which)) {
                        //Senao, se o item ja esta no array, remove ele
                        arrayClientesSelecionados.remove(Integer.valueOf(which));
                    }
                }
            });
            dialog.setCancelable(false);
            dialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String item = "";
                    arrayClientes.clear();
                    for(int i = 0; i < arrayClientesSelecionados.size(); i++){
                        item = item + clientes[arrayClientesSelecionados.get(i)];
                        arrayClientes.add(clientes[arrayClientesSelecionados.get(i)]);
                        if(i != arrayClientesSelecionados.size() - 1) {
                            item = item + ", ";
                        }
                    }
                    textViewClientes.setText(item);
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
                    for(int i = 0; i < checkboxesClientes.length; i++){
                        checkboxesClientes[i] = false;
                        arrayClientesSelecionados.clear();
                        arrayClientes.clear();
                        textViewClientes.setText("");
                    }
                }
            });

            AlertDialog alert = dialog.create();
            alert.show();
        }

        if(v.getId() == R.id.buttonCadastrarRota){

            String nome = editTextNomeRota.getText().toString();

            if(nome.isEmpty()){
                editTextNomeRota.setError("Este campo é obrigatório");
            }
            if(usuario.isEmpty()){
                Toast.makeText(CadastroRotas.this, "Selecione o Usuário", Toast.LENGTH_LONG).show();
            }
            if(arrayDias.isEmpty()){
                Toast.makeText(CadastroRotas.this, "Selecione o(s) Dia(s) da Semana", Toast.LENGTH_LONG).show();
            }
            if(arrayClientes.isEmpty()){
                Toast.makeText(CadastroRotas.this, "Selecione o(s) Cliente(s)", Toast.LENGTH_LONG).show();
            }

            if(!nome.isEmpty() && !usuario.isEmpty() && !arrayDias.isEmpty() && !arrayClientes.isEmpty()){
                db.cadastrarRota(new Rota(nome, db.getUsuario(usuario).getId()), arrayDias, arrayClientes);

                Toast.makeText(CadastroRotas.this,"Cadastrado com Sucesso", Toast.LENGTH_LONG).show();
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
        getMenuInflater().inflate(R.menu.cadastro_rotas, menu);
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
