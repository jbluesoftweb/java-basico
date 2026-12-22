package jbluesoft.text;

import java.util.Locale;

public class StringExample {
    void main() {
        String name = " Napoleon Bonaparte";
        String email = "napo@gmail.com";
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        String clean = convertLowercase(clearSpace(name));
        //IO.println(convertUppercase(clean));
       //IO.println(name.length());
        IO.println(searchWord(clean,"Bonaparte".toLowerCase()));
        IO.println(clean.startsWith("n"));
        IO.println(clean.endsWith("e"));
        IO.println(clean.indexOf("o"));
        IO.println(clean.lastIndexOf("o"));
        IO.println(email.matches(regex));

    }

    static boolean searchWord(String txt, String w){
        return txt.contains(w);
    }

    static String convertLowercase(String w){
        return w.toLowerCase();
    }

    static String convertUppercase(String w){
        return w.toUpperCase();
    }
    static String clearSpace(String w){
        return w.trim();
    }
}


