import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n=========== MENU PRINCIPAL ===========");
            System.out.println("1. Calculadora básica");
            System.out.println("2. Número par o impar");
            System.out.println("3. Tabla de multiplicar");
            System.out.println("4. Contador de vocales");
            System.out.println("5. Promedio de notas");
            System.out.println("6. Estudiante");
            System.out.println("7. Cuenta bancaria");
            System.out.println("8. Herencia de vehículos");
            System.out.println("9. Matriz 3x3");
            System.out.println("10. Sistema básico de inventario");
            System.out.println("11. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    calculadoraBasica();
                    break;

                case 2:
                    numeroParImpar();
                    break;

                case 3:
                    tablaMultiplicar();
                    break;

                case 4:
                    contadorVocales();
                    break;

                case 5:
                    promedioNotas();
                    break;

                case 6:
                    Estudiante();
                    break;

                case 7:
                    cuentaBancaria();
                    break;

                case 8:
                    herenciaVehiculos();
                    break;

                case 9:
                    matriz3x3();
                    break;

                case 10:
                    sistemaInventario();
                    break;

                case 11:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 11);
    }

    public static void calculadoraBasica() {

        double num1, num2;

        System.out.print("Digite el primer número: ");
        num1 = sc.nextDouble();

        System.out.print("Digite el segundo número: ");
        num2 = sc.nextDouble();

        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("División: " + (num1 / num2));
        } else {
            System.out.println("No se puede dividir entre cero.");
        }
    }

    public static void numeroParImpar() {

        int numero;

        System.out.print("Digite un número: ");
        numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("El número es PAR.");
        } else {
            System.out.println("El número es IMPAR.");
        }
    }

    public static void tablaMultiplicar() {

        int numero;

        System.out.print("Digite un número: ");
        numero = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }

    public static void contadorVocales() {

        sc.nextLine();

        String texto;
        int contador = 0;

        System.out.print("Digite una palabra o frase: ");
        texto = sc.nextLine().toLowerCase();

        for (int i = 0; i < texto.length(); i++) {

            char letra = texto.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i'
                    || letra == 'o' || letra == 'u') {

                contador++;
            }
        }

        System.out.println("Cantidad de vocales: " + contador);
    }

    public static void promedioNotas() {

        double nota1, nota2, nota3, promedio;

        System.out.print("Digite nota 1: ");
        nota1 = sc.nextDouble();

        System.out.print("Digite nota 2: ");
        nota2 = sc.nextDouble();

        System.out.print("Digite nota 3: ");
        nota3 = sc.nextDouble();

        promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("Promedio: " + promedio);
    }

    public static void Estudiante() {

        sc.nextLine();

        System.out.print("Digite nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Digite matrícula: ");
        int matricula = sc.nextInt();

        System.out.print("Digite nota: ");
        double nota = sc.nextDouble();

        Estudiante e = new Estudiante(nombre, matricula, nota);

        e.mostrarDatos();
    }

    public static void cuentaBancaria() {

        CuentaBancaria cuenta = new CuentaBancaria("Anthony", 5000);

        cuenta.mostrarSaldo();

        System.out.print("Digite monto a depositar: ");
        double deposito = sc.nextDouble();

        cuenta.depositar(deposito);

        cuenta.mostrarSaldo();
    }

    public static void herenciaVehiculos() {

        Carro carro = new Carro("Toyota", 2022, 4);

        carro.mostrarInformacion();
    }

    public static void matriz3x3() {

        int matriz[][] = new int[3][3];

        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 3; columna++) {

                System.out.print("Digite valor: ");
                matriz[fila][columna] = sc.nextInt();
            }
        }

        System.out.println("\nMatriz:");

        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 3; columna++) {

                System.out.print(matriz[fila][columna] + "\t");
            }

            System.out.println();
        }
    }

    public static void sistemaInventario() {

        sc.nextLine();

        System.out.print("Digite nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Digite cantidad: ");
        int cantidad = sc.nextInt();

        System.out.print("Digite precio: ");
        double precio = sc.nextDouble();

        Producto p = new Producto(nombre, cantidad, precio);

        p.mostrarProducto();
    }
}