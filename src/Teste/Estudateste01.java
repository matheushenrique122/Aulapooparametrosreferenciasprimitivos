package Teste;

import Calculadora.Estudante;
import Calculadora.ImpressoraEstudante;

public class Estudateste01 {
    public static void main(String[] args) {

        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();
        estudante01.nome = "Matheus";
        estudante01.ano = 24;
        estudante01.sexo = 'M';

        estudante02.nome = "Maria Fernanda";
        estudante02.ano = 23;
        estudante02.sexo = 'F';

        impressora.imprime(estudante01);
        impressora.imprime(estudante02);

        System.out.println("----------------------");

        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
    }
}
