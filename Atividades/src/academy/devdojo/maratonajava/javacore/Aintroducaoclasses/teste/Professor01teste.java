package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.teste;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Professor;

public class Professor01teste {
    static void main() {
        Professor professor = new Professor();
        professor.Nome = "Mestre kami";
        professor.idade = 352;
        professor.sexo = 'M';

        System.out.println("Nome : " + professor.Nome + "; idade : " + professor.idade + "; sexo : " + professor.sexo);
    }
}