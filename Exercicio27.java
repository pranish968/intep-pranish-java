class Idade {

    String idade = "30";

    int converterParaInt() {
        return Integer.parseInt(idade);
    }

    float converterParaFloat() {
        return Float.parseFloat(idade);
    }
}
public class Exercicio27 {
    public static void main(String[] args) {

        Idade obj = new Idade();

        int idadeInt = obj.converterParaInt();
        float idadeFloat = obj.converterParaFloat();

        System.out.println("Valor Int: " + idadeInt);
        System.out.println("Valor Float: " + idadeFloat);
    }
}
