package academy.devdojo.maratonajava.javacore.Bintroducaometodos.text;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Calculadora;

public class Calculadora01teste {
    static void main() {
        Calculadora calculadora = new Calculadora();
        calculadora.somaDoisNumeros();
        System.out.println("Finalizando CalculadoraTeste01");
        calculadora.subtraiDoisNumeros();
        System.out.println("Finalizando CalculadoraTeste02");
    }
}
