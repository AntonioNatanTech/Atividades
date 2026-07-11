package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class Calculadora {

    public void somaDoisNumeros() {
        System.out.println(10 + 10);
    }

    public void subtraiDoisNumeros() {
        System.out.println(21 - 9);
    }

    public void multiplicaçãoDoisNumeros(int num, int num2) {
        System.out.println(num * num2);
    }

    public double divididosDoisNumeros(double num, double num2) {
        if (num2 == 0) {
            return 0;
        }
        return num / num2;
    }

    public double divididosDoisNumeros2(double num, double num2) {
        if (num2 == 0) {
            return 0;
        }
        return num / num2;
    }

    public void alteraDoisnumeros(int numero1,int numero2){
    numero1 = 99;
    numero2 = 33;

        System.out.println("Dentro do alteraDoisNumeros");
        System.out.println("Num1" + numero1);
        System.out.println("Num2" + numero2);
    }
    public void somaArray(int[] numeros){
        int soma = 0;
        for (int num : numeros){
            soma += num;
        }
        System.out.println(soma);
    }
    public void somaVarArgs(int... numeros){
            int soma = 0;
        for (int num : numeros)
            soma += num;
    }
}
