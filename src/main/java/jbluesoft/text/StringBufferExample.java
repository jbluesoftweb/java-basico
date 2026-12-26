package jbluesoft.text;

public class StringBufferExample {

     void main() throws InterruptedException{
        var buf = new StringBuffer();
        Runnable tarea = () -> {
            for (int i = 0; i < 1000; i++) buf.append('x');
        };
        var h1 = new Thread(tarea);
        var h2 = new Thread(tarea);
        h1.start();
        h2.start();
        h1.join();
        h2.join();
        IO.println(buf.length());         // 2000
    }

}
