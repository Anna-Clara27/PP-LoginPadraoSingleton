/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainlogin;

/**
 *
 * @author Anna
 */
public class Login {
    
    private static Login instancia;

    private String usuario;
    private String senha;

    private Login() {
    }

    public static Login getInstance() {
        if (instancia == null) {
            instancia = new Login();
        }
        return instancia;
    }

    public boolean autenticar(String usuario, String senha) {
   
        if (this.usuario == null || this.senha == null) {
            return false;
        }
        
        if (usuario == null || senha == null) {
            return false;
        }
        
        return this.usuario.equals(usuario) && this.senha.equals(senha);
    }

    public boolean cadastrar(String usuario, String senha) {
        if (usuario == null || senha == null) {
            return false;
        }
        
        if (usuario.trim().isEmpty() || senha.trim().isEmpty()) {
            return false;
        }
        
        this.usuario = usuario;
        this.senha = senha;
        return true;
    }
}