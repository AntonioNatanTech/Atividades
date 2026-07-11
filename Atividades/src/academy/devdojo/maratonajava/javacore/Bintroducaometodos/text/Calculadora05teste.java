package academy.devdojo.maratonajava.javacore.Bintroducaometodos.text;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Calculadora;

public class Calculadora05teste {
    static void main() {
        Calculadora calculadora = new Calculadora();
        int[] numeros = {1,2,3,4,5};
        calculadora.somaArray(numeros);
        calculadora.somaVarArgs(1,2,3,4,5,6,7);
    }
}