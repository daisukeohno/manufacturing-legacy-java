package com.example.equipbatch;

import com.example.equipbatch.model.EquipReading;
import com.example.equipbatch.service.EquipAlertJudge;
import com.example.equipbatch.service.EquipReadingParser;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EquipAlertJudgeTest {

    private static final Path INPUT = Paths.get("../data/equip_readings_daily.csv");
    private static final Path EXPECTED = Paths.get("../data/expected_alerts.csv");

    @Test
    void allFourteenReadingsMatchExpectedAlerts() throws Exception {
        List<EquipReading> readings = new EquipReadingParser().parse(INPUT);

        EquipAlertJudge judge = new EquipAlertJudge();
        readings.forEach(judge::judge);

        int idx = 0;
        try (BufferedReader br = Files.newBufferedReader(EXPECTED, StandardCharsets.UTF_8)) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] cols = line.split(",");
                EquipReading actual = readings.get(idx);

                assertEquals(cols[0], actual.getEquipno(), "equipno mismatch at row " + idx);
                assertEquals(cols[2], actual.getAlert(), "alert mismatch for " + actual.getEquipno());
                assertEquals(cols[3], actual.getInspflg(), "inspflg mismatch for " + actual.getEquipno());
                idx++;
            }
        }

        assertEquals(14, idx, "expected 14 golden rows");
    }
}
