package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.teste;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Estudante;

public class Estudante02teste {
    static void main() {
        Estudante Aluno = new Estudante();
        Estudante Aluno2 = new Estudante();


        Aluno.Nome = "Sanji";

        System.out.println(Aluno.Nome);
        System.out.println(Aluno.idade);
        System.out.println(Aluno.sexo);
        System.out.println(Aluno);

        System.out.println("------------------");

        System.out.println(Aluno2.Nome);
        System.out.println(Aluno2.idade);
        System.out.println(Aluno2.sexo);
        System.out.println(Aluno);
    }
}
