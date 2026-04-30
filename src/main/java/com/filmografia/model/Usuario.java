package com.filmografia.model;

/**
 * Clase que representa a un Usuario administrador.
 * 
 * @author Fernando Rodriguez Caro
 */
public class Usuario {
    private int id;
    private String login;
    private String clave;

    public Usuario() {}

    public Usuario(String login, String clave) {
        this.login = login;
        this.clave = clave;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
}
