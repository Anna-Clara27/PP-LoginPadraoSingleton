/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainlogin;

/**
 *
 * @author Anna
 */
import java.util.Scanner;

public class MainLogin {

    public static void main(String[] args) {
      
       Scanner sc = new Scanner(System.in);

        Login login = Login.getInstance();
        VerificadorBot bot = new VerificadorBot();

        System.out.println("=== Cadastro de usuario ===");

        System.out.print("Usuario: ");
        String usuario = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (login.cadastrar(usuario, senha)) {
            System.out.println("Usuario cadastrado com sucesso!");
        } else {
            System.out.println("Falha no cadastro! Usuario e senha nao podem estar vazios.");
            sc.close();
            return;
        }

        System.out.println("\n=== Tela de Login ===");

        System.out.print("Usuario: ");
        String user = sc.nextLine();

        System.out.print("Senha: ");
        String pass = sc.nextLine();

        String codigo = bot.gerarCodigo();

        System.out.println("Digite o codigo para verificar se voce nao e um bot: " + codigo);

        String resposta = sc.nextLine();

        if (!codigo.equals(resposta)) {
            System.out.println("Falha na verificacao de bot!");
            sc.close();
            return;
        }

        if (login.autenticar(user, pass)) {
            System.out.println("Login realizado com sucesso!");
        } else {
            System.out.println("Usuario ou senha incorretos!");
        }

        sc.close();
    }
}