package com.example.equipbatch.service;

import com.example.equipbatch.model.EquipReading;
import org.springframework.stereotype.Service;

@Service
public class EquipAlertJudge {

    public void judge(EquipReading r) {
        if ("M".equals(r.getEquiptype())) {
            judgeMotor(r);
        } else if ("C".equals(r.getEquiptype())) {
            judgeCompressor(r);
        } else {
            judgeDefault(r);
        }
    }

    private void judgeMotor(EquipReading r) {
        if (r.getVib() > 7.1) {
            r.setAlert("STOP");
        } else if (r.getTemp() > 95.0) {
            r.setAlert("STOP");
        } else if (r.getRunhr() > 8000 && r.getVib() > 4.5) {
            r.setAlert("CRITICAL");
        } else if (r.getVib() > 4.5) {
            r.setAlert("WARNING");
        } else {
            r.setAlert("NORMAL");
        }
    }

    private void judgeCompressor(EquipReading r) {
        if (r.getPress() > 1.20) {
            r.setAlert("STOP");
            r.setInspflg("Y");
        } else if (r.getVib() > 5.0) {
            r.setAlert("CRITICAL");
        } else if (r.getVib() > 3.0) {
            r.setAlert("WARNING");
        } else {
            r.setAlert("NORMAL");
        }
    }

    private void judgeDefault(EquipReading r) {
        if (r.getVib() > 6.0) {
            r.setAlert("CRITICAL");
        } else if (r.getVib() > 3.5) {
            r.setAlert("WARNING");
        } else {
            r.setAlert("NORMAL");
        }
    }
}
