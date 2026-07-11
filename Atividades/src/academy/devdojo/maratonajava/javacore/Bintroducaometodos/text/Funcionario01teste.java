package academy.devdojo.maratonajava.javacore.Bintroducaometodos.text;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Funcionário;

public class Funcionario01teste {
    static void main() {
        Funcionário funcionário1 = new Funcionário();

        System.out.println("---------------");

        funcionário1.nome = "Grazi";
        funcionário1.idade = 17;
        funcionário1.salario = new double[]{2100, 2423.50, 1900};

        funcionário1.imprime();
        funcionário1.imprimiMediaSalario();

    }

}