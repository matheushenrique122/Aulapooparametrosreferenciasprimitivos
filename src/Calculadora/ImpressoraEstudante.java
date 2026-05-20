package Calculadora;

public class ImpressoraEstudante {
    public void imprime (Estudante estudante){
        System.out.println("-----------------------");

        System.out.println(estudante.nome);
        System.out.println(estudante.ano);
        System.out.println(estudante.sexo);

        estudante.nome = "Tufão";
    }
}
