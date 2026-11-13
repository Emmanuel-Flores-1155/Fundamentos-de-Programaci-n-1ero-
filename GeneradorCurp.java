import java.util.Scanner;

public class GeneradorCurp {

    static Scanner sc = new Scanner(System.in);

    static String nombreCompleto, apellidoPaterno, apellidoMaterno;
    static String fechaNacimiento, sexo, entidad;
    static String curp;

    public static void main(String[] args) {

        System.out.println("--------------------------------");
        System.out.println("        CONSULTA TU CURP");
        System.out.println("--------------------------------");
        System.out.println("    *** DATOS PERSONALES ***");
        System.out.print("Ingrese su nombre completo: ");
        nombreCompleto = sc.nextLine();
        System.out.print("Ingrese su apellido paterno: ");
        apellidoPaterno = sc.nextLine();
        System.out.print("Ingrese su apellido materno: ");
        apellidoMaterno = sc.nextLine();
        System.out.print("Ingrese su fecha de nacimiento (DD/MM/AAAA): ");
        fechaNacimiento = sc.nextLine();
        while (fechaNacimiento.length() != 10 || fechaNacimiento.charAt(2) != '/' || fechaNacimiento.charAt(5) != '/') {
            System.out.print("Formato incorrecto. Ingrese nuevamente (DD/MM/AAAA): ");
            fechaNacimiento = sc.nextLine();
        }
        System.out.print("Ingrese su sexo (H/M): ");
        sexo = sc.nextLine().toUpperCase();
        while (!sexo.equals("H") && !sexo.equals("M")) {
            System.out.print("Dato incorrecto. Ingrese H o M: ");
            sexo = sc.nextLine().toUpperCase();
        }
        System.out.print("Ingrese su entidad federativa: ");
        entidad = normalizar(sc.nextLine());
        while (obtenerClaveEstado().equals("XX")) {
            System.out.print("Entidad no reconocida. Ingrese nuevamente: ");
            entidad = normalizar(sc.nextLine());
        }
        curp = generarCURP();

        System.out.println("\n*** RESULTADO ***");
        System.out.println("Nombre: " + nombreCompleto);
        System.out.println("Apellido paterno: " + apellidoPaterno);
        System.out.println("Apellido materno: " + apellidoMaterno);
        System.out.println("CURP GENERADA: " + curp);

    }

    static String normalizar(String palabra) {

        palabra = palabra.trim().toUpperCase();
        palabra = palabra.replace("Á", "A");
        palabra = palabra.replace("É", "E");
        palabra = palabra.replace("Í", "I");
        palabra = palabra.replace("Ó", "O");
        palabra = palabra.replace("Ú", "U");
        palabra = palabra.replace("Ü", "U");
        palabra = palabra.replace("Ñ", "X");

        return palabra;
    }

    static String obtenerPrimerNombre(String nombre) {
        nombre = normalizar(nombre);
        String primerNombre = "";
        for (int i = 0; i < nombre.length(); i++) {
            if (nombre.charAt(i) == ' ') {
                break;
            }
            primerNombre += nombre.charAt(i);
        }
        return primerNombre;
    }

    static String obtenerPrimeraLetra(String palabra) {
        palabra = normalizar(palabra);
        return palabra.substring(0, 1);
    }

    static String obtenerPrimeraVocal(String palabra) {
        palabra = normalizar(palabra);
        for (int i = 1; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);
            if (letra == 'A' || letra == 'E' ||
                    letra == 'I' || letra == 'O' ||
                    letra == 'U') {
                return String.valueOf(letra);
            }
        }
        return "X";
    }

    static String obtenerPrimeraConsonante(String palabra) {
        palabra = normalizar(palabra);
        for (int i = 1; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);
            if (Character.isLetter(letra) &&
                    letra != 'A' && letra != 'E' &&
                    letra != 'I' && letra != 'O' &&
                    letra != 'U') {
                return String.valueOf(letra);
            }
        }
        return "X";
    }

    static String obtenerFecha() {
        String anio = fechaNacimiento.substring(8, 10);
        String mes = fechaNacimiento.substring(3, 5);
        String dia = fechaNacimiento.substring(0, 2);
        return anio + mes + dia;
    }

    static String obtenerClaveEstado() {
        String clave = "";
        switch (entidad) {

            case "AGUASCALIENTES": clave = "AS"; break;
            case "BAJA CALIFORNIA": clave = "BC"; break;
            case "BAJA CALIFORNIA SUR": clave = "BS"; break;
            case "CAMPECHE": clave = "CC"; break;
            case "COAHUILA": clave = "CL"; break;
            case "COLIMA": clave = "CM"; break;
            case "CHIAPAS": clave = "CS"; break;
            case "CHIHUAHUA": clave = "CH"; break;
            case "CIUDAD DE MÉXICO":
            case "CDMX":
            case "DISTRITO FEDERAL": clave = "DF"; break;
            case "DURANGO": clave = "DG"; break;
            case "GUANAJUATO": clave = "GT"; break;
            case "GUERRERO": clave = "GR"; break;
            case "HIDALGO": clave = "HG"; break;
            case "JALISCO": clave = "JC"; break;
            case "MÉXICO":
            case "ESTADO DE MÉXICO": clave = "MC"; break;
            case "MICHOACÁN": clave = "MN"; break;
            case "MORELOS": clave = "MS"; break;
            case "NAYARIT": clave = "NT"; break;
            case "NUEVO LEÓN": clave = "NL"; break;
            case "OAXACA": clave = "OC"; break;
            case "PUEBLA": clave = "PL"; break;
            case "QUERETARO": clave = "QT"; break;
            case "QUINTANA ROO": clave = "QR"; break;
            case "SAN LUIS POTOSÍ": clave = "SP"; break;
            case "SINALOA": clave = "SL"; break;
            case "SONORA": clave = "SR"; break;
            case "TABASCO": clave = "TC"; break;
            case "TAMAULIPAS": clave = "TS"; break;
            case "TLAXCALA": clave = "TL"; break;
            case "VERACRUZ": clave = "VZ"; break;
            case "YUCATÁN": clave = "YN"; break;
            case "ZACATECAS": clave = "ZS"; break;
            case "EXTRANJERO": clave = "NE"; break;

            default: clave = "XX"; break;
        }
        return clave;
    }


    static String generarCamposRandom() {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String random = "";
        for (int i = 0; i < 2; i++) {
            int posicion = (int)(Math.random() * caracteres.length());
            random += caracteres.charAt(posicion);
        }
        return random;
    }

    static String generarCURP() {

        String primerNombre = obtenerPrimerNombre(nombreCompleto);
        String resultado = "";

        resultado += obtenerPrimeraLetra(apellidoPaterno);
        resultado += obtenerPrimeraVocal(apellidoPaterno);
        resultado += obtenerPrimeraLetra(apellidoMaterno);
        resultado += obtenerPrimeraLetra(primerNombre);

        resultado += obtenerFecha();
        resultado += sexo;
        resultado += obtenerClaveEstado();

        resultado += obtenerPrimeraConsonante(apellidoPaterno);
        resultado += obtenerPrimeraConsonante(apellidoMaterno);
        resultado += obtenerPrimeraConsonante(primerNombre);

        resultado += generarCamposRandom();

        return resultado;
    }
}
