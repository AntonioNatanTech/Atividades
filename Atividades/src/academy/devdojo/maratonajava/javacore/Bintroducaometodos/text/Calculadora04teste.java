package academy.devdojo.maratonajava.javacore.Bintroducaometodos.text;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Calculadora;

public class Calculadora04teste {
    static void main() {
        Calculadora calculadora = new Calculadora();
        int a = 1;
        int b = 2;
        calculadora.alteraDoisnumeros(a, b);
        System.out.println("Dentro CalculadoreTest04");
        System.out.println("Num1" + a);
        System.out.println("Num2" + b);
    }
}