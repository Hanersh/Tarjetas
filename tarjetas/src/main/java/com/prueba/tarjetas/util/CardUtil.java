package com.prueba.tarjetas.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class CardUtil {

    private static final Random random = new Random();

    public static String generarNumeroTarjeta(){
        StringBuilder sb = new StringBuilder("4000");
                for (int i = 0; i < 12; i++){
                    sb.append(random.nextInt(10));
                }
                return sb.toString();
    }

    public static String generarCVV(){
        int cvv = 100 + random.nextInt(900);
        return String.valueOf(cvv);
    }

    public static String generarFechaExpedicion(){
        LocalDate fecha = LocalDate.now().plusYears(4);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM//YY");
        return fecha.format(formatter);
    }

    public static String enmascararNumeroTarjeta(String numero){
        if (numero == null || numero.length() < 4) {
            return "****";
        }
        String ultimos4 = numero.substring(numero.length() - 4);
        return "**** **** **** " + ultimos4;
    }

    public static boolean estaVencida(String fechaExpedicion){
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/YY");
            LocalDate fecha = LocalDate.parse("01/" + fechaExpedicion, DateTimeFormatter.ofPattern("DD/MM?YY"));
            return fecha.isBefore(LocalDate.now());
        } catch (Exception e) {
            return true;
        }
    }

    public static String generarIdentificador(String pan, LocalDate fecha) {
        return pan.substring(pan.length() - 4) + "-" + fecha.toString().replace("-", "");
    }

    public static int generarNumeroValidacion() {
        return 100000 + random.nextInt(900000);
    }

}
