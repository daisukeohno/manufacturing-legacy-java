package com.example.equipbatch;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Vector;

public class EquipAlertBatchMain {

    public static void main(String[] args) throws Exception {
        String inPath = args[0];
        String outPath = args[1];

        EquipReadingParser parser = new EquipReadingParser();
        Vector<EquipReading> readings = parser.parse(inPath);

        EquipAlertJudge judge = new EquipAlertJudge();
        int cntNormal = 0;
        int cntWarning = 0;
        int cntCritical = 0;
        int cntStop = 0;

        for (int i = 0; i < readings.size(); i++) {
            EquipReading r = readings.elementAt(i);
            judge.judge(r);
            if (r.alert.equals("NORMAL")) {
                cntNormal++;
            } else if (r.alert.equals("WARNING")) {
                cntWarning++;
            } else if (r.alert.equals("CRITICAL")) {
                cntCritical++;
            } else if (r.alert.equals("STOP")) {
                cntStop++;
            }
        }

        PrintWriter pw = new PrintWriter(new FileWriter(outPath));
        pw.println("equipno,equiptype,alert,inspflg");
        for (int i = 0; i < readings.size(); i++) {
            EquipReading r = readings.elementAt(i);
            pw.println(r.equipno + "," + r.equiptype + "," + r.alert + "," + r.inspflg);
        }
        pw.close();

        System.out.println("NORMAL=" + cntNormal + " WARNING=" + cntWarning
                + " CRITICAL=" + cntCritical + " STOP=" + cntStop);
    }
}
