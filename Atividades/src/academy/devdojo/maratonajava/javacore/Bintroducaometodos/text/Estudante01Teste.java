package academy.devdojo.maratonajava.javacore.Bintroducaometodos.text;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class Estudante01Teste {
    static void main() {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

        estudante1.nome = "midorya";
        estudante1.idade = 17;
        estudante1.sexo = 'M';

        estudante2.nome = "sakura";
        estudante2.idade = 23;
        estudante2.sexo = 'F';

       estudante1.imprime();
       estudante2.imprime();
    }
}
