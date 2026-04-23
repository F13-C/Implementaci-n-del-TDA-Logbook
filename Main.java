public class Main {
    public static void main(String[] args) {

        // Caso 1: Mes ejemplo
        Logbook log1 = new Logbook(1, 2002);
        System.out.println("Días en enero 2002: " + log1.daysInMonth());

        //  Caso 2: Febrero no bisiesto
        Logbook log2 = new Logbook(2, 2021);
        System.out.println("Días en feb 2021: " + log2.daysInMonth());

        //  Caso 3: Febrero bisiesto
        Logbook log3 = new Logbook(2, 2000);
        System.out.println("Días en feb 2000: " + log3.daysInMonth());

        // Caso 4: Registro de entradas
        Logbook log4 = new Logbook(3, 2023);
        log4.putEntry(1, 100);
        log4.putEntry(15, 200);

        System.out.println("Día 1: " + log4.getEntry(1));
        System.out.println("Día 15: " + log4.getEntry(15));

        //  Caso 5: Actualizar entrada
        log4.putEntry(1, 300);
        System.out.println("Día 1 actualizado: " + log4.getEntry(1));

        //  Caso 6: Primer y último día
        log4.putEntry(1, 50);
        log4.putEntry(log4.daysInMonth(), 99);

        System.out.println("Primer día: " + log4.getEntry(1));
        System.out.println("Último día: " + log4.getEntry(log4.daysInMonth()));

        // Caso 7: Mes inválido
        try {
            Logbook log5 = new Logbook(13, 2021);
        } catch (Exception e) {
            System.out.println("Error detectado: " + e.getMessage());
        }
    }
}