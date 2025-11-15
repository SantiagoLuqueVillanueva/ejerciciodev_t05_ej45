public class App {
    public static void main(String[] args) throws Exception {
        long numeroIntroducido = Long.parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
        long posicion = Long.parseLong(System.console().readLine("Introduzca la posición dentro del número: "));
        long nuevoDigito = Long.parseLong(System.console().readLine("Introduzca el nuevo digito: "));

        long numero = numeroIntroducido;
        long volteado = 0;

        while (numero != 0) {
            volteado = (volteado * 10) + (numero % 10);
            numero /= 10;
        }

        long numeroFinal = 0;

        for (int i = 0; i < posicion - 1; i++) {
            numeroFinal = (numeroFinal * 10) + (volteado % 10);
            volteado /= 10;
        }

        volteado /= 10;
        numeroFinal = (numeroFinal * 10) + nuevoDigito;

        while (volteado != 0) {
            numeroFinal = (numeroFinal * 10) + (volteado % 10);
            volteado /= 10;
        }

        System.out.println("El número resultante es: " + numeroFinal);
    }
}
