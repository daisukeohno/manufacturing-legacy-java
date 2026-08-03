package com.example.equipbatch.service;

import com.example.equipbatch.model.EquipReading;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Service
public class EquipReadingParser {

    public List<EquipReading> parse(String path) throws IOException {
        return parse(Paths.get(path));
    }

    public List<EquipReading> parse(Path path) throws IOException {
        List<EquipReading> result = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                result.add(toReading(line.split(",")));
            }
        }
        return result;
    }

    private EquipReading toReading(String[] cols) {
        EquipReading r = new EquipReading();
        r.setEquipno(cols[0]);
        r.setEquiptype(cols[1]);
        r.setLinecd(cols[2]);
        r.setVib(Double.parseDouble(cols[3]));
        r.setTemp(Double.parseDouble(cols[4]));
        r.setPress(Double.parseDouble(cols[5]));
        r.setRunhr(Integer.parseInt(cols[6]));
        r.setYmd(Integer.parseInt(cols[7]));
        r.setOprid(cols[8]);
        return r;
    }
}
