package com.example.douglas.ovosholambra.activities;

import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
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
import android.widget.Toast;

import com.example.douglas.ovosholambra.helper.*;
import com.example.douglas.ovosholambra.entidades.*;
import com.example.douglas.ovosholambra.R;

import java.util.ArrayList;
import java.util.List;

public class CadastroUsuarios extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    DatabaseHelper db = new DatabaseHelper(this);

    EditText editTextLoginCadastro;
    EditText editTextSenhaCadastro;
    EditText editTextConfirmarSenha;

    Button buttonCadastrarUsuario;

    Spinner spinnerTipoAcesso;

    String item = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_usuarios);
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

        editTextLoginCadastro = (EditText) findViewById(R.id.editTextLoginCadastro);
        editTextSenhaCadastro = (EditText) findViewById(R.id.editTextSenhaCadastro);
        editTextConfirmarSenha = (EditText) findViewById(R.id.editTextConfirmarSenha);

        spinnerTipoAcesso = (Spinner) findViewById(R.id.spinnerTipoAcesso);

        List<String> tipoAcesso = new ArrayList<>();
        tipoAcesso.add(0, "Selecione o Tipo de Acesso");
        tipoAcesso.add("Usuário");
        tipoAcesso.add("Administrador");

        ArrayAdapter adapter = new ArrayAdapter<String>(this, R.layout.support_simple_spinner_dropdown_item, tipoAcesso);
        spinnerTipoAcesso.setAdapter(adapter);
        spinnerTipoAcesso.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if(parent.getItemAtPosition(position).equals("Selecione o Tipo de Acesso")){
                    item = "";
                }else{
                    item = parent.getItemAtPosition(position).toString();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        buttonCadastrarUsuario = (Button) findViewById(R.id.buttonCadastrarUsuario);
        buttonCadastrarUsuario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String login = editTextLoginCadastro.getText().toString();
                String senha = editTextSenhaCadastro.getText().toString();
                String confirmarSenha = editTextConfirmarSenha.getText().toString();

                if (login.isEmpty()) {
                    editTextLoginCadastro.setError("Este campo é obrigatório");
                }
                if (senha.isEmpty()) {
                    editTextSenhaCadastro.setError("Este campo é obrigatório");
                }
                if (confirmarSenha.isEmpty()) {
                    editTextConfirmarSenha.setError("Este campo é obrigatório");
                }
                if (!senha.equals(confirmarSenha)) {
                    editTextConfirmarSenha.setError("Senhas não conferem");
                }
                if (item.isEmpty()) {
                    Toast.makeText(CadastroUsuarios.this, "Selecione o Tipo de Acesso", Toast.LENGTH_LONG).show();
                }

                if(!login.isEmpty() && !senha.isEmpty() && !confirmarSenha.isEmpty() && senha.equals(confirmarSenha) && !item.isEmpty()){
                    db.cadastarUsuario(new Usuario(login, senha, item));

                    Toast.makeText(CadastroUsuarios.this,"Cadastrado com Sucesso", Toast.LENGTH_LONG).show();
                    db.closeDB();
                    finish();
                }
            }
        });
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
        getMenuInflater().inflate(R.menu.cadastro_usuarios, menu);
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
