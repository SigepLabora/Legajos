package com.labora.group.sigep.advanced.dominio.utilitarios;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class StringUtil {
    private static final String PATRON_ENTERO = "-?\\d+";

    public static boolean esEntero(String s) {
        return Optional.ofNullable(s).filter(x -> x.matches(PATRON_ENTERO)).isPresent();
    }

    public static Integer convertirEnEntero(String s) {
        if(esEntero(s))
            return Integer.valueOf(s);
        return null;
    }

    public static String quitarEspacios(String s) {
        return Optional.ofNullable(s).map(String::trim).orElse(s);
    }

    public static boolean tieneDatos(String s) {
        return Optional.ofNullable(s).filter(x -> !x.isEmpty()).isPresent();
    }

    public static boolean tieneDatosSinEspacios(String s) {
        return Optional.ofNullable(s).filter(x -> !x.strip().isEmpty()).isPresent();
    }

    public static boolean noTieneDatos(String s) {
        return !tieneDatos(s);
    }

    public static boolean tieneDatosTrim(String s) {
        return Optional.ofNullable(s).map(String::trim).filter(x -> !x.isEmpty()).isPresent();
    }

    public static String convertirEnDosDecimales(Object objeto) {
        if(objeto instanceof BigDecimal numero)
            return numero.setScale(2, RoundingMode.HALF_EVEN).toString();

        var numero = Optional.ofNullable(objeto);
        if(!numero.isPresent())
            return "";

        String s = numero.get().toString();
        s = s.replace(",", "");
        boolean negativo = false;
        if(s.matches("-?\\d+(\\.\\d+)?")) {
            s = s.replace(",", ".");

            if(s.indexOf("-") == 0) {
                s = s.substring(1, s.length());
                negativo = true;
            }

            String[] partes;
            if(s.contains("."))
                partes = s.split("\\.");
            else
                partes = new String[]{s, "00"};

            s = partes[1];

            if(s.length() >= 10)
                s = s.substring(0, 9);

            partes[1] = s;

            int sumarEntero = 0;
            if(partes[1].length() == 1)
                partes[1] += "0";
            else if(partes[1].length() >= 3) {
                int n3 = Integer.parseInt(partes[1].charAt(2) + "");
                int n2 = Integer.parseInt(partes[1].charAt(1) + "");
                int n1 = Integer.parseInt(partes[1].charAt(0) + "");

                if(n3 >= 5) {
                    n2++;

                    if(n2 >= 10) {
                        n2 = 0;
                        n1++;
                    }

                    if(n1 >= 10) {
                        n1 = 0;
                        sumarEntero++;
                    }
                }

                partes[1] = n1 + "" + n2;
            }

            if(sumarEntero > 0) {
                int n = Integer.parseInt(partes[0]);
                if(negativo)
                    n--;
                else
                    n++;
                partes[0] = n + "";
            }

            s = partes[0] + "." + partes[1];

            if(negativo)
                s = "-" + s;
            return s;
        }
        return "0.00";
    }

    public static String formatPorMiles(Object object) {
        Optional<Object> optional = Optional.ofNullable(object);
        if(!optional.isPresent())
            return "";

        String s = optional.get().toString();
        s = s.replace(",", "");
        if(s.matches("-?\\d+(\\.\\d+)?")) {
            //Damos formato de separadores de miles
            String nuevo = "", parteEntera, parteDecimal = "";

            if(s.contains(".")) {
                parteEntera = s.split("\\.")[0];
                parteDecimal = "." + s.split("\\.")[1];
            } else
                parteEntera = s;

            boolean negativo = parteEntera.charAt(0) == '-';
            if(negativo)
                parteEntera = parteEntera.substring(1);

            int cont_miles = 0;
            for(int i = parteEntera.length() - 1; i >= 0; i--) {
                if(cont_miles == 3) //0; 1; 2;
                {
                    nuevo = "," + nuevo;
                    cont_miles = 0;
                }

                nuevo = parteEntera.charAt(i) + nuevo;
                cont_miles++;
            }

            return (negativo ? "-" : "") + nuevo + parteDecimal;
        } else
            return "0.00";
    }

    public static String enDosDecimalesPorMiles(Object object) {
        return formatPorMiles(convertirEnDosDecimales(object));
    }
}