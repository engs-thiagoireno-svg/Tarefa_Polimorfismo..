package Att_03;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Produto> lista = new ArrayList<>();

        lista.add(new Produto("Notebook", 3500.0, 2));
        lista.add(new Produto("Mouse", 80.0, 5));
        lista.add(new Produto("Teclado", 150.0, 3));

        for (Produto p : lista) {
            System.out.println(p);
        }
    }
}