package model;

import java.sql.Connection;

import java.sql.DriverManager;

public class Conexcion {

    String bd = "uct";
    String usuario = "root";
    String clave = "3306";
    String puerto = "3306";
    String url = "jdbc:mysql://localhost:" + puerto + "/" + bd;

    Connection conectar = null;
    

    
}


