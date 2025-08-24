package com.eduardovenancio.cpfverify;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Digite o CPF: ");
        Scanner document = new Scanner(System.in);
        String valueDocument = document.nextLine().replaceAll("\\D", "");
        // Primeiros 9 números do CPF e Ultimos dois números verificadores
        String stringDocument = valueDocument.substring(0, 9);
        String finalDigit = valueDocument.substring(9, 11);
        
        // Obtem o primeiro digito verificador
        Person p1 = new Person(stringDocument);
        int firstDigit = p1.validate();
        String firstDocDigit = stringDocument + String.valueOf(firstDigit);
        
        // Segundo digito verificador
        Person p2 = new Person(firstDocDigit);
        int secondDigit = p2.validate();
        String secondDocDigit = firstDocDigit + String.valueOf(secondDigit);
    
        // Verifica se ambos os digitos são válidos
        String compareDigit = String.valueOf(firstDigit) + String.valueOf(secondDigit);
        if (finalDigit.equals(compareDigit)) {
            System.out.println("Válido, CPF: " + secondDocDigit);
        } else {
            System.out.println("Inválido, CPF: " + secondDocDigit);
        }
    }
}
