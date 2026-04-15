import DadosUsuario.ContasUsuarios;
import DadosUsuario.SalvarUsuario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        SalvarUsuario repositorio = new SalvarUsuario();


        System.out.print("Informe o nome da pessoa: ");
        String NameUser = input.next();



        if (repositorio.getAccount().contains(NameUser)) {
            System.out.println("Usuario " + NameUser + "," + "Encontrado !");
            
        } else {
            System.out.println("Usuario " + NameUser+ "," + " Não Encontrado !");
            
        }


    }
    }