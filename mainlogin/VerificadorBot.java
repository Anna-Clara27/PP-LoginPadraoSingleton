/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainlogin;

/**
 *
 * @author Anna
 */
import java.util.Random;

public class VerificadorBot {
   
    public String gerarCodigo() {

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789@#$";
        String codigo = "";

        Random random = new Random();

        for (int i = 0; i < 5; i++) {
            int indice = random.nextInt(caracteres.length());
            codigo += caracteres.charAt(indice);
        }

        return codigo;
    }
}