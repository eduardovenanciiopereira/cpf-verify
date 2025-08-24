package com.eduardovenancio.cpfverify;

public class Person {
    private String document;
    
    // Construtor
    public Person(String document) {
        this.document = document;
    }
    
    public int validate() {
        // Var com tamanho do CPF e Somado com 1
        int size = this.document.length();
        int weight = size + 1;
        
        // Setar o valor da soma, depois da multiplicação
        int resultSum = 0;
        for (int i = 0; i < this.document.length(); i++) {
            int number = Character.getNumericValue(document.charAt(i));
            resultSum += number * weight;
            weight--;
        }

        // Retorna o valor verificador
        int restDivision = resultSum % 11;
        int resultDigit;
        
        if (restDivision < 2) {
            resultDigit = 0;
        } else {
            resultDigit = 11 - restDivision;
        }
        
        return resultDigit;
    }
}