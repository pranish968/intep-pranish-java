public class atividade13 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Por favor, insira a temperatura como argumento.");
            return;
        }

        double temperatura = Double.parseDouble(args[0]);

        if (temperatura >= 100) {
            System.out.println("A água está a ferver!");
        } else {
            System.out.println("A água não está a ferver.");
        }
    }
}
