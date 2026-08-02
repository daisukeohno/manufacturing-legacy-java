package com.example.equipbatch;

public class EquipAlertJudge {

    public void judge(EquipReading r) {
        if (r.equiptype.equals("M")) {
            judgeMotor(r);
        } else if (r.equiptype.equals("C")) {
            judgeCompressor(r);
        } else {
            judgeDefault(r);
        }
    }

    private void judgeMotor(EquipReading r) {
        if (r.vib > 7.1) {
            r.alert = "STOP";
        } else if (r.temp > 95.0) {
            r.alert = "STOP";
        } else if (r.runhr > 8000 && r.vib > 4.5) {
            r.alert = "CRITICAL";
        } else if (r.vib > 4.5) {
            r.alert = "WARNING";
        } else {
            r.alert = "NORMAL";
        }
    }

    private void judgeCompressor(EquipReading r) {
        if (r.press > 1.20) {
            r.alert = "STOP";
            r.inspflg = "Y";
        } else if (r.vib > 5.0) {
            r.alert = "CRITICAL";
        } else if (r.vib > 3.0) {
            r.alert = "WARNING";
        } else {
            r.alert = "NORMAL";
        }
    }

    private void judgeDefault(EquipReading r) {
        if (r.vib > 6.0) {
            r.alert = "CRITICAL";
        } else if (r.vib > 3.5) {
            r.alert = "WARNING";
        } else {
            r.alert = "NORMAL";
        }
    }
}
