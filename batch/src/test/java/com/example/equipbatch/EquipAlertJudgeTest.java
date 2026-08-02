package com.example.equipbatch;

import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Vector;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EquipAlertJudgeTest {

    @Test
    public void allFourteenReadingsMatchExpectedAlerts() throws Exception {
        String inPath = "../data/equip_readings_daily.csv";
        String expectedPath = "../data/expected_alerts.csv";

        EquipReadingParser parser = new EquipReadingParser();
        Vector<EquipReading> readings = parser.parse(inPath);

        EquipAlertJudge judge = new EquipAlertJudge();
        for (int i = 0; i < readings.size(); i++) {
            judge.judge(readings.elementAt(i));
        }

        BufferedReader br = new BufferedReader(new FileReader(expectedPath));
        br.readLine(); // header

        int idx = 0;
        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue;
            }
            String[] cols = line.split(",");
            EquipReading actual = readings.elementAt(idx);

            assertEquals(cols[0], actual.equipno, "equipno mismatch at row " + idx);
            assertEquals(cols[2], actual.alert, "alert mismatch for " + actual.equipno);
            assertEquals(cols[3], actual.inspflg, "inspflg mismatch for " + actual.equipno);
            idx++;
        }
        br.close();

        assertEquals(14, idx, "expected 14 golden rows");
    }
}
