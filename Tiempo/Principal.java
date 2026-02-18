package Tiempo;

public class Principal {

    public static void main(String[] args) {
        // Constante N
        final long N = 1000;

        // Variables para medir el tiempo
        long tm0;
        long tmFinal;

        // 1. Medir el tiempo inicial
        tm0 = System.currentTimeMillis();

        // 2. Ciclo for de 0 a N-1
        for (long i = 0; i < N; i++) {
            // Aquí puedes hacer cualquier operación dentro del ciclo
        }

        // 3. Medir el tiempo final
        tmFinal = System.currentTimeMillis();

        // 4. Calcular el tiempo transcurrido
        long tmtrans = tmFinal - tm0;
        System.out.println("Tiempo transcurrido: " + tmtrans + " milisegundos");

        // 5. Si el tiempo es muy corto se hara un ciclo doblemente anidado
        if (tmtrans == 0) {
            System.out.println("El tiempo es demasiado corto, se realizará un ciclo anidado.");

            tm0 = System.currentTimeMillis();

            for (long i = 0; i < N; i++) {
                for (long j = 0; j < N; j++) {
                    // Operaciones dentro del ciclo anidado
                }
            }

            tmFinal = System.currentTimeMillis();
            tmtrans = tmFinal - tm0;
            System.out.println("Tiempo transcurrido con ciclo anidado: " + tmtrans + " milisegundos");
        }

        // 6. Si el tiempo sigue siendo muy corto, aumentar el tamaño de N
        if (tmtrans <= 5) {
            System.out.println("El tiempo sigue siendo demasiado corto, aumentando N.");
            final long nuevoN = 100000;

            tm0 = System.currentTimeMillis();

            for (long i = 0; i < nuevoN; i++) {
                for (long j = 0; j < nuevoN; j++) {
                    // Operaciones dentro del ciclo anidado
                }
            }

            tmFinal = System.currentTimeMillis();
            tmtrans = tmFinal - tm0;
            System.out.println("Tiempo transcurrido con nuevo N: " + tmtrans + " milisegundos");
        }
    }
}
