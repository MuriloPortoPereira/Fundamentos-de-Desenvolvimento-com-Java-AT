
public class Validador {
    public static String[] separarCampos(String linha) {

        if (linha.isBlank()) {
            return null;
        }

        String[] campos = linha.trim().split(";", -1);

        if (campos.length != 4) {
            return null;
        }

        for (int i = 0; i < campos.length; i++) {
            campos[i] = campos[i].trim();
        }

        return campos;
    }

    public static String normalizarCodigo(String codigo){
        return codigo.replace(" ", "").replace(".", "").replace("-", "");
    }

    public static boolean verificarCodigo(String codigo) {
        if (codigo.length() != 13) {
            return false;
        }

        for (int i = 0; i < codigo.length(); i++) {
            if (!Character.isDigit(codigo.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public static boolean[] verificarCodigo(String[] codigos) {
        boolean[] resultado = new boolean[codigos.length];

        for (int i = 0; i < codigos.length; i++) {
            resultado[i] = verificarCodigo(codigos[i]);
        }

        return resultado;
    }
}
