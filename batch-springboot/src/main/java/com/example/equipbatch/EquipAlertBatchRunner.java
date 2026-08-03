package com.example.equipbatch;

import com.example.equipbatch.model.EquipReading;
import com.example.equipbatch.service.EquipAlertJudge;
import com.example.equipbatch.service.EquipReadingParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Component
public class EquipAlertBatchRunner implements ApplicationRunner {

    private final EquipReadingParser parser;
    private final EquipAlertJudge judge;
    private final String defaultInputPath;
    private final String defaultOutputPath;

    public EquipAlertBatchRunner(EquipReadingParser parser,
                                 EquipAlertJudge judge,
                                 @Value("${batch.input-path}") String defaultInputPath,
                                 @Value("${batch.output-path}") String defaultOutputPath) {
        this.parser = parser;
        this.judge = judge;
        this.defaultInputPath = defaultInputPath;
        this.defaultOutputPath = defaultOutputPath;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        List<String> positional = args.getNonOptionArgs();
        String inPath = positional.size() > 0 ? positional.get(0) : defaultInputPath;
        String outPath = positional.size() > 1 ? positional.get(1) : defaultOutputPath;

        List<EquipReading> readings = parser.parse(inPath);

        int cntNormal = 0;
        int cntWarning = 0;
        int cntCritical = 0;
        int cntStop = 0;
        for (EquipReading r : readings) {
            judge.judge(r);
            if ("NORMAL".equals(r.getAlert())) {
                cntNormal++;
            } else if ("WARNING".equals(r.getAlert())) {
                cntWarning++;
            } else if ("CRITICAL".equals(r.getAlert())) {
                cntCritical++;
            } else if ("STOP".equals(r.getAlert())) {
                cntStop++;
            }
        }

        write(Paths.get(outPath), readings);

        System.out.println("NORMAL=" + cntNormal + " WARNING=" + cntWarning
                + " CRITICAL=" + cntCritical + " STOP=" + cntStop);
    }

    private void write(Path outPath, List<EquipReading> readings) throws Exception {
        Path parent = outPath.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (BufferedWriter bw = Files.newBufferedWriter(outPath, StandardCharsets.UTF_8);
             PrintWriter pw = new PrintWriter(bw)) {
            pw.println("equipno,equiptype,alert,inspflg");
            for (EquipReading r : readings) {
                pw.println(r.getEquipno() + "," + r.getEquiptype() + "," + r.getAlert() + "," + r.getInspflg());
            }
        }
    }
}
