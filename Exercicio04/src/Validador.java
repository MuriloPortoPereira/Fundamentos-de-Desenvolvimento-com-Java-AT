
public class Validador {
    public static String[] separarCampos(String linha) {

        if (linha.isBlank()) {
            return null;
        }

        String[] campos = linha.split(";", -1);

        if (campos.length != 4) {
            return null;
        }

        return campos;
    }

    public static String normalizarCodigo(String codigo){
        return codigo.replace(" ", "").replace(".", "").replace("-", "");
    }

    public static boolean verificarCodigo(String codigo){
        if (codigo.length() != 13) {
            return false;
        }

        for (int i = 0; i < codigo.length(); i++){
            if (!Character.isDigit(codigo.charAt(i))){
            return false;
            }
        }

        return true;

    }

}
