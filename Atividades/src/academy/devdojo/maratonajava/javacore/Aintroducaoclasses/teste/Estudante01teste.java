package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.teste;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Estudante;

public class Estudante01teste {
    static void main() {
        Estudante Aluno = new Estudante();
        Aluno.Nome = "Alison";
        Aluno.idade = 17;
        Aluno.sexo = 'M';

        System.out.println(Aluno.Nome);
        System.out.println(Aluno.idade);
        System.out.println(Aluno.sexo);
        System.out.println(Aluno);
    }
}