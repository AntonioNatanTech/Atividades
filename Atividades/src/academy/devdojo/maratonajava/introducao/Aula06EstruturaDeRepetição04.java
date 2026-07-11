package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepetição04 {
    //Dado o valor de um carro descubra quantas vezes ele pode ser parcelado
    //condição que o valor da parcela >= 1000
    static void main() {
        double valorTotal = 50000;
        for (int parcela = 1; parcela <= valorTotal ; parcela++) {
            double valorParcela = valorTotal/parcela;
            if(valorParcela < 2500){
                break;
            }
            System.out.println("Parcela " + parcela +" R$" + valorParcela);
        }
        }
    }