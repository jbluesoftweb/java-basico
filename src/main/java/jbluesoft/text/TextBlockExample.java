package jbluesoft.text;

public class TextBlockExample {
    void main(){
    // Antes
            String antes = "{\n" +
                    "  \"nombre\": \"Java\"\n" +
                    "}\n";

    // Con text block
            String ahora = """
            {
              "nombre": "Java"
            }
            """;
            IO.println(antes.equals(ahora)); // true


        IO.println("""
        Hola""".equals("Hola"));      // true

        IO.println("""
        Hola
        """.equals("Hola\n"));        // true

        IO.print("""
        uno
          dos
        """);          // "dos" conserva 2 espacios

        IO.print("""
        uno
    """);              // "uno" conserva 4 espacios

        IO.println("""
        Este es un texto muy largo \
        en una sola línea.""");

        IO.println("""
        rojo  \s
        verde \s""");  // ambas líneas miden 7 caracteres

        IO.println("""
        Dijo "hola" y escribió \""" al final""");

        String saludo = """
        Hola %s, tienes %d años.""".formatted("Ana", 30);
        IO.println(saludo);    // Hola Ana, tienes 30 años.


        String html = """
        <ul>
            <li>Java</li>
        </ul>
        """;

        String sql = """
        SELECT id, nombre
        FROM usuarios
        WHERE activo = 1
        """;
    }
}
