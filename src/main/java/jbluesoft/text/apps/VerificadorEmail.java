package jbluesoft.text.apps;

public class VerificadorEmail {

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    void main() {
        String email = IO.readln("Escribe tu correo: ").strip();
        IO.println(esValido(email) ? "¡Formato válido!" : "¡Formato inválido!");
    }

    static boolean esValido(String email) {
        return email.matches(EMAIL_REGEX);
    }
}