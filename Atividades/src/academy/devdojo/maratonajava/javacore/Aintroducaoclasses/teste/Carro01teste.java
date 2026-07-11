package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.teste;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;

public class Carro01teste {
    static void main() {
        Carro carrog = new Carro();
        Carro carrof = new Carro();

        carrog.Nome = "Palio";
        carrog.modelo = 'M';
        carrog.ano = 2024;

        carrof.Nome = "\nPorshe";
        carrof.modelo = 'P';
        carrof.ano = 2015;

        carrog = carrof;

        System.out.println(carrog.Nome);
        System.out.println(carrog.modelo);
        System.out.println(carrog.ano);

        System.out.println(carrof.Nome);
        System.out.println(carrof.modelo);
        System.out.println(carrof.ano);

    }
}