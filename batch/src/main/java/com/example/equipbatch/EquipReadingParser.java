package com.example.equipbatch;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Vector;

public class EquipReadingParser {

    public Vector<EquipReading> parse(String path) throws IOException {
        Vector<EquipReading> result = new Vector<EquipReading>();
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line = br.readLine();
        line = br.readLine();
        while (line != null) {
            if (line.trim().length() > 0) {
                String[] cols = line.split(",");
                EquipReading r = new EquipReading();
                r.equipno = cols[0];
                r.equiptype = cols[1];
                r.linecd = cols[2];
                r.vib = Double.parseDouble(cols[3]);
                r.temp = Double.parseDouble(cols[4]);
                r.press = Double.parseDouble(cols[5]);
                r.runhr = Integer.parseInt(cols[6]);
                r.ymd = Integer.parseInt(cols[7]);
                r.oprid = cols[8];
                result.addElement(r);
            }
            line = br.readLine();
        }
        br.close();
        return result;
    }
}
