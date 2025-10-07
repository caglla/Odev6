package com.rd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


    public class Kelimeler {

        public static boolean tekrarVarMi (String kelime) {
            for (int i= 0; i < kelime.length(); i++) {
                char c = kelime.charAt(i);
                if (kelime.indexOf(c) != kelime.lastIndexOf(c)) {
                    return true;
                }
            }
            return false;
        }
        public static void main(String [] args) {
            String [] kelimeler = {"adana", "mersin", "arkada", "badana"};
            List <String> tekrarliKelimeler = new ArrayList<>();

            for (String kelime : kelimeler) {
                if (tekrarVarMi(kelime)) {
                    tekrarliKelimeler.add(kelime);
                    if (tekrarliKelimeler.size() == 2) break;
                }
            }
            System.out.println("Tekrar eden harf içeren 2 kelime: " +
                    tekrarliKelimeler.get(0) + ", " + tekrarliKelimeler.get(1));

            String birlesik = tekrarliKelimeler.get(0) + tekrarliKelimeler.get(1);
            List<Character> harfler = new ArrayList<>();
            for (char c : birlesik.toCharArray()) {
                if (!harfler.contains(c))
                    harfler.add(c);
            }
            Collections.shuffle(harfler);

            StringBuilder yeniKelime = new StringBuilder();
            for (char c : harfler) yeniKelime.append(c);

            System.out.println("Oluşan yeni kelime; " + yeniKelime);
        }
    }

