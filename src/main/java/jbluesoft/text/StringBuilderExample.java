package jbluesoft.text;

public class StringBuilderExample {

    void main() {
        String palabra = "anilina";
        boolean esPalindromo = new StringBuilder(palabra).reverse().toString().equals(palabra);
        IO.println(esPalindromo);             // true

    }

    static void appendWord(StringBuilder txt, CharSequence word){
        txt.append(word);
    }

    static void deleteSegment(StringBuilder txt, int start, int end){
        txt.delete(start, end);
    }

    static int search(StringBuilder txt, String word) {
       return txt.indexOf(word);
    }
    static void replaceWord(StringBuilder txt, int start, int end, String word){
        txt.replace(start,end, word);
    }


}
