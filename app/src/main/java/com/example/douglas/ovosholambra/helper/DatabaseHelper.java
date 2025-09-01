package com.example.douglas.ovosholambra.helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.douglas.ovosholambra.entidades.*;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final int VERSAO_BANCO = 1;
    private static final String BANCO_NOME = "banco";

    public static final String comandoSQL = "CREATE TABLE IF NOT EXISTS cliente ("
            + "id INTEGER PRIMARY KEY,"
            + "nome VARCHAR(45) NOT NULL,"
            + "razaoSocial VARCHAR(45) NOT NULL,"
            + "cnpj_cpf INTEGER NOT NULL,"
            + "endereco VARCHAR(45) NOT NULL,"
            + "telefone INTEGER NOT NULL"
            + ");";

    public static final String comandoSQL2 = "CREATE TABLE IF NOT EXISTS produto ("
            + "id INTEGER PRIMARY KEY,"
            + "codigo INTEGER NOT NULL,"
            + "nome VARCHAR(45) NOT NULL,"
            + "preco DOUBLE NOT NULL"
            + ");";

    public static final String comandoSQL3 = "CREATE TABLE IF NOT EXISTS cliente_produto ("
            + "cliente_id INTEGER NOT NULL,"
            + "produto_id INTEGER NOT NULL,"
            + "PRIMARY KEY(cliente_id, produto_id),"

            + "CONSTRAINT fk_cliente_produto_cliente "
            + "FOREIGN KEY (cliente_id) "
            + "REFERENCES cliente (id),"

            + "CONSTRAINT fk_cliente_produto_produto "
            + "FOREIGN KEY (produto_id) "
            + "REFERENCES produto (id)"
            + ");";

    public static final String comandoSQL4 = "CREATE TABLE IF NOT EXISTS venda ("
            + "id INTEGER PRIMARY KEY,"
            + "quantidade INTEGER NOT NULL,"
            + "valor DOUBLE NOT NULL,"
            + "data DATE NOT NULL"
            + ");";

    public static final String comandoSQL5 = "CREATE TABLE IF NOT EXISTS cliente_produto_venda ("
            + "cliente_produto_cliente_id INT NOT NULL,"
            + "cliente_produto_produto_id INT NOT NULL,"
            + "venda_id INT,"
            + "PRIMARY KEY(cliente_produto_cliente_id, cliente_produto_produto_id, venda_id),"

            + "CONSTRAINT fk_cliente_produto_venda_cliente_produto "
            + "FOREIGN KEY (cliente_produto_cliente_id, cliente_produto_produto_id) "
            + "REFERENCES cliente_produto (cliente_id, produto_id),"

            + "CONSTRAINT fk_cliente_produto_venda_venda "
            + "FOREIGN KEY (venda_id) "
            + "REFERENCES venda (id)"
            + ");";

    public static final String comandoSQL6 = "CREATE TABLE IF NOT EXISTS dia_semana ("
            + "id INTEGER PRIMARY KEY,"
            + "nome VARCHAR(45) NOT NULL"
            + ");";

    public static final String comandoSQL7 = "CREATE TABLE IF NOT EXISTS usuario ("
            + "id INTEGER PRIMARY KEY,"
            + "login VARCHAR(45) NOT NULL,"
            + "senha VARCHAR(45) NOT NULL,"
            + "tipoAcesso VARCHAR(45) NOT NULL"
            + ");";

    public static final String comandoSQL8 = "CREATE TABLE IF NOT EXISTS rota ("
            + "id INTEGER PRIMARY KEY,"
            + "nome VARCHAR(45) NOT NULL,"
            + "usuario_id INT NOT NULL,"

            + "CONSTRAINT fk_rota_usuario "
            + "FOREIGN KEY (usuario_id) "
            + "REFERENCES usuario (id)"
            + ");";

    public static final String comandoSQL9 = "CREATE TABLE IF NOT EXISTS dia_semana_rota ("
            + "dia_semana_id INTEGER NOT NULL,"
            + "rota_id INTEGER NOT NULL,"
            + "PRIMARY KEY(dia_semana_id,rota_id),"

            + "CONSTRAINT fk_dia_semana_rota_dia_semana "
            + "FOREIGN KEY (dia_semana_id) "
            + "REFERENCES dia_semana (id),"

            + "CONSTRAINT fk_dia_semana_rota_rota "
            + "FOREIGN KEY (rota_id) "
            + "REFERENCES rota (id)"
            + ");";

    public static final String comandoSQL10 = "CREATE TABLE IF NOT EXISTS gasto ("
            + "id INTEGER PRIMARY KEY,"
            + "motivo VARCHAR(45) NOT NULL"
            + ");";

    public static final String comandoSQL11 = "CREATE TABLE IF NOT EXISTS gasto_usuario ("
            + "gasto_id INTEGER NOT NULL,"
            + "usuario_id INTEGER NOT NULL,"
            + "valor DOUBLE NOT NULL,"
            + "data DATE NOT NULL,"
            + "PRIMARY KEY(gasto_id,usuario_id),"

            + "CONSTRAINT fk_gasto_usuario_gasto "
            + "FOREIGN KEY (gasto_id) "
            + "REFERENCES gasto (id),"

            + "CONSTRAINT fk_gasto_usuario_usuario "
            + "FOREIGN KEY (usuario_id) "
            + "REFERENCES usuario (id)"
            + ");";

    public static final String comandoSQL12 = "CREATE TABLE IF NOT EXISTS rota_cliente ("
            + "rota_id INTEGER NOT NULL,"
            + "cliente_id INTEGER NOT NULL,"
            + "PRIMARY KEY(rota_id,cliente_id),"

            + "CONSTRAINT fk_rota_cliente_cliente "
            + "FOREIGN KEY (cliente_id) "
            + "REFERENCES cliente (id),"

            + "CONSTRAINT fk_rota_cliente_rota "
            + "FOREIGN KEY (rota_id)"
            + "REFERENCES rota (id)"
            + ");";

    public static final String comandoSQL13 = "CREATE TABLE IF NOT EXISTS usuario_produto ("
            + "usuario_id INTEGER NOT NULL,"
            + "produto_id INTEGER NOT NULL,"
            + "quantidade INTEGER NOT NULL,"
            + "data DATE NOT NULL,"
            + "PRIMARY KEY(usuario_id,produto_id),"

            + "CONSTRAINT fk_usuario_produto_produto "
            + "FOREIGN KEY (produto_id) "
            + "REFERENCES produto (id),"

            + "CONSTRAINT fk_usuario_produto_usuario "
            + "FOREIGN KEY (usuario_id) "
            + "REFERENCES usuario (id)"
            + ");";

    public static final String comandoSQL14 = "INSERT OR REPLACE INTO dia_semana VALUES "
            + "(1, 'Segunda-feira'),"
            + "(2, 'Terça-feira'),"
            + "(3, 'Quarta-feira'),"
            + "(4, 'Quinta-feira'),"
            + "(5, 'Sexta-feira'),"
            + "(6, 'Sábado');";

    public DatabaseHelper(Context context) {
        super(context, BANCO_NOME, null,VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Ao executar a classe DatabaseHelper o conteudo da variavel "comandoSQL" será executado no banco
        // da aplicação que esta representado no objeto "db" passando no onCreate
        db.execSQL(comandoSQL);
        db.execSQL(comandoSQL2);
        db.execSQL(comandoSQL3);
        db.execSQL(comandoSQL4);
        db.execSQL(comandoSQL5);
        db.execSQL(comandoSQL6);
        db.execSQL(comandoSQL7);
        db.execSQL(comandoSQL8);
        db.execSQL(comandoSQL9);
        db.execSQL(comandoSQL10);
        db.execSQL(comandoSQL11);
        db.execSQL(comandoSQL12);
        db.execSQL(comandoSQL13);
        db.execSQL(comandoSQL14);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // on upgrade dá drop nas tabelas velhas
        db.execSQL("DROP TABLE IF EXISTS cliente");
        db.execSQL("DROP TABLE IF EXISTS produto");
        db.execSQL("DROP TABLE IF EXISTS cliente_produto");
        db.execSQL("DROP TABLE IF EXISTS venda");
        db.execSQL("DROP TABLE IF EXISTS cliente_produto_venda");
        db.execSQL("DROP TABLE IF EXISTS usuario");
        db.execSQL("DROP TABLE IF EXISTS rota");
        db.execSQL("DROP TABLE IF EXISTS rota_dia_semana_rota");
        db.execSQL("DROP TABLE IF EXISTS gasto");
        db.execSQL("DROP TABLE IF EXISTS gasto_usuario");
        db.execSQL("DROP TABLE IF EXISTS rota_cliente");
        db.execSQL("DROP TABLE IF EXISTS usuario_produto");

        // cria novas tabelas
        onCreate(db);
    }

    // ---------------------------------- produto ------------------------------------------------//

    public void cadastrarProduto(Produto produto){
        try{
            //Verificando qual é o banco de dados da aplicação
            SQLiteDatabase bd = getWritableDatabase();

            //Passagem de valores a serem inseridos na tabela (cliente)
            ContentValues valores = new ContentValues();

            //Valores.put("COLUNA DA TABELA" , valor);
            valores.put("codigo", produto.getCodigo());
            valores.put("nome", produto.getNome());
            valores.put("preco", produto.getPreco());

            //Inserindo os valores
            bd.insert("produto", null, valores);

        }catch(Exception e) {
            e.printStackTrace();
        }
    }

    public Produto getProduto(String nome){
        Produto produto = new Produto();
        try{
            SQLiteDatabase bd = getReadableDatabase();

            Cursor cursor = bd.rawQuery("select * from produto where nome = ?", new String[]{nome});

            if(cursor != null) {
                cursor.moveToFirst();
            }

            produto.setId(cursor.getInt(cursor.getColumnIndex("id")));
            produto.setCodigo(cursor.getInt(cursor.getColumnIndex("codigo")));
            produto.setNome(cursor.getString(cursor.getColumnIndex("nome")));
            produto.setPreco(cursor.getDouble(cursor.getColumnIndex("preco")));

        }catch (Exception e){
            e.printStackTrace();
        }
        return produto;
    }

    public ArrayList<String> listarProdutos(){
        ArrayList<String> produtos = new ArrayList<String>();
        try{
            //Busca o banco de dados para leitura
            SQLiteDatabase bd = getReadableDatabase();

            //Cria um objeto Cursor para montar o comando SELECT
            Cursor cursor = bd.rawQuery("select nome from produto",null);
            if(cursor != null){
                cursor.moveToFirst();
                do {
                    produtos.add(cursor.getString(0));
                } while(cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return produtos;
    }

    // ---------------------------------- cliente ------------------------------------------------//

    public void cadastrarCliente(Cliente cliente, ArrayList<String> produtos){
        try {
            //Verificando qual é o banco de dados da aplicação
            SQLiteDatabase bd = getWritableDatabase();

            //Passagem de valores a serem inseridos na tabela (cliente)
            ContentValues valores = new ContentValues();

            //Valores.put("COLUNA DA TABELA" , valor);
            valores.put("nome", cliente.getNome());
            valores.put("razaoSocial", cliente.getRazaoSocial());
            valores.put("cnpj_cpf", cliente.getCnpj_cpf());
            valores.put("endereco", cliente.getEndereco());
            valores.put("telefone", cliente.getTelefone());

            //Inserindo os valores
            bd.insert("cliente", null, valores);

            if(!produtos.isEmpty()){
                for(String produto : produtos){
                    cadastarClienteProduto(cliente, getProduto(produto));
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public Cliente getCliente(String nome){
        Cliente cliente = new Cliente();
        try{
            SQLiteDatabase bd = getReadableDatabase();
            Cursor cursor = bd.rawQuery("select * from cliente where nome = ?", new String[]{nome});
            if(cursor != null) {
                cursor.moveToFirst();
            }
            cliente.setId(cursor.getInt(cursor.getColumnIndex("id")));
            cliente.setNome(cursor.getString(cursor.getColumnIndex("nome")));
            cliente.setRazaoSocial(cursor.getString(cursor.getColumnIndex("razaoSocial")));
            cliente.setCnpj_cpf(cursor.getInt(cursor.getColumnIndex("cnpj_cpf")));
            cliente.setEndereco(cursor.getString(cursor.getColumnIndex("endereco")));
            cliente.setTelefone(cursor.getInt(cursor.getColumnIndex("telefone")));

        }catch (Exception e){
            e.printStackTrace();
        }
        return cliente;
    }

    public ArrayList<String> listarClientes(){
        ArrayList<String> clientes = new ArrayList<String>();
        try{
            //Busca o banco de dados para leitura
            SQLiteDatabase bd = getReadableDatabase();

            //Cria um objeto Cursor para montar o comando SELECT
            Cursor cursor = bd.rawQuery("select nome from cliente",null);
            if(cursor != null){
                cursor.moveToFirst();
                do {
                    clientes.add(cursor.getString(0));
                } while(cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return clientes;
    }

    // ---------------------------------- cliente_produto ----------------------------------------//

    public void cadastarClienteProduto(Cliente cliente, Produto produto){
        try{
            SQLiteDatabase bd = getWritableDatabase();

            ContentValues valores = new ContentValues();

            valores.put("cliente_id", cliente.getId());
            valores.put("produto_id", produto.getId());

            bd.insert("cliente_produto", null, valores);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // ------------------------------------ usuario ----------------------------------------------//

    public void cadastarUsuario(Usuario usuario){
        try{
            SQLiteDatabase bd = getWritableDatabase();

            ContentValues valores = new ContentValues();

            valores.put("login", usuario.getLogin());
            valores.put("senha", usuario.getSenha());
            valores.put("tipoAcesso", usuario.getTipoAcesso());

            bd.insert("usuario", null, valores);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public Usuario getUsuario(String login){
        Usuario usuario = new Usuario();
        try{
            SQLiteDatabase bd = getReadableDatabase();
            Cursor cursor = bd.rawQuery("select * from usuario where login = ?", new String[]{login});
            if(cursor != null) {
                cursor.moveToFirst();
            }
            usuario.setId(cursor.getInt(cursor.getColumnIndex("id")));
            usuario.setLogin(cursor.getString(cursor.getColumnIndex("login")));
            usuario.setSenha(cursor.getString(cursor.getColumnIndex("senha")));
            usuario.setTipoAcesso(cursor.getString(cursor.getColumnIndex("tipoAcesso")));

        }catch (Exception e) {
            e.printStackTrace();
        }
        return usuario;
    }

    public ArrayList<String> listarUsuarios() {
        ArrayList<String> usuarios = new ArrayList<String>();
        try {
            //Busca o banco de dados para leitura
            SQLiteDatabase bd = getReadableDatabase();

            //Cria um objeto Cursor para montar o comando SELECT
            Cursor cursor = bd.rawQuery("select login from usuario", null);
            if (cursor != null) {
                cursor.moveToFirst();
                do {
                    usuarios.add(cursor.getString(0));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    // ------------------------------------ dia_semana -------------------------------------------//

    public Dia_Semana getDia_Semana(String nome){
        Dia_Semana dia_semana = new Dia_Semana();
        try{
            SQLiteDatabase bd = getReadableDatabase();
            Cursor cursor = bd.rawQuery("select * from dia_semana where nome = ?", new String[]{nome});
            if(cursor != null) {
                cursor.moveToFirst();
            }

            dia_semana.setId(cursor.getInt(cursor.getColumnIndex("id")));
            dia_semana.setNome(cursor.getString(cursor.getColumnIndex("nome")));

        }catch (Exception e){
            e.printStackTrace();
        }
        return dia_semana;
    }

    public ArrayList<String> listarDias_Semana(){
        ArrayList<String> dias = new ArrayList<String>();
        try{
            //Busca o banco de dados para leitura
            SQLiteDatabase bd = getReadableDatabase();

            //Cria um objeto Cursor para montar o comando SELECT
            Cursor cursor = bd.rawQuery("select nome from dia_semana",null);
            if(cursor != null){
                cursor.moveToFirst();
                do {
                    dias.add(cursor.getString(0));
                } while(cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return dias;
    }

    // -------------------------------------- rota -----------------------------------------------//

    public void cadastrarRota(Rota rota, ArrayList<String> dias_semana, ArrayList<String> clientes){
        try {
            //Verificando qual é o banco de dados da aplicação
            SQLiteDatabase bd = getWritableDatabase();

            //Passagem de valores a serem inseridos na tabela (cliente)
            ContentValues valores = new ContentValues();

            //Valores.put("COLUNA DA TABELA" , valor);
            valores.put("nome", rota.getNome());
            valores.put("usuario_id", rota.getUsuario_id());

            //Inserindo os valores
            bd.insert("rota", null, valores);

            ContentValues valores2 = new ContentValues();

            for(String dia_semana : dias_semana){
                cadastarDia_Semana_Rota(getDia_Semana(dia_semana), rota);
            }

            for(String cliente : clientes){
                cadastarRotaCliente(rota, getCliente(cliente));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public Rota getRota(String nome){
        Rota rota = new Rota();
        try{
            SQLiteDatabase bd = getReadableDatabase();
            Cursor cursor = bd.rawQuery("select * from rota where nome = ?", new String[]{nome});
            if(cursor != null) {
                cursor.moveToFirst();
            }

            rota.setId(cursor.getInt(cursor.getColumnIndex("id")));
            rota.setNome(cursor.getString(cursor.getColumnIndex("nome")));
            rota.setUsuario_id(cursor.getInt(cursor.getColumnIndex("usuario_id")));

        }catch (Exception e){
            e.printStackTrace();
        }
        return rota;
    }

    public ArrayList<String> listarRota(){
        ArrayList<String> rotas = new ArrayList<String>();
        try{
            //Busca o banco de dados para leitura
            SQLiteDatabase bd = getReadableDatabase();

            //Cria um objeto Cursor para montar o comando SELECT
            Cursor cursor = bd.rawQuery("select nome from rota",null);
            if(cursor != null){
                cursor.moveToFirst();
                do {
                    rotas.add(cursor.getString(0));
                } while(cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return rotas;
    }

    // --------------------------------- dia_semana_rota------------------------------------------//

    public void cadastarDia_Semana_Rota(Dia_Semana dia_semana, Rota rota){
        try{
            SQLiteDatabase bd = getWritableDatabase();

            ContentValues valores = new ContentValues();

            valores.put("dia_semana_id", dia_semana.getId());
            valores.put("rota_id", rota.getId());

            bd.insert("dia_semana_rota", null, valores);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // --------------------------------- rota_cliente --------------------------------------------//

    public void cadastarRotaCliente(Rota rota, Cliente cliente){
        try{
            SQLiteDatabase bd = getWritableDatabase();

            ContentValues valores = new ContentValues();

            valores.put("rota_id", rota.getId());
            valores.put("cliente_id", cliente.getId());

            bd.insert("rota_cliente", null, valores);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // ------------------------------------- outros ----------------------------------------------//

    // fechar banco
    public void closeDB() {
        SQLiteDatabase db = this.getReadableDatabase();
        if (db != null && db.isOpen())
            db.close();
    }

    // get datetime
    private String getDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm:ss", Locale.getDefault());
        Date date = new Date();
        return dateFormat.format(date);
    }
}
