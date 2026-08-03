package com.example.equipbatch.model;

public class EquipReading {

    private String equipno;
    private String equiptype;
    private String linecd;
    private double vib;
    private double temp;
    private double press;
    private int runhr;
    private int ymd;
    private String oprid;
    private String alert;
    private String inspflg = "N";

    public String getEquipno() {
        return equipno;
    }

    public void setEquipno(String equipno) {
        this.equipno = equipno;
    }

    public String getEquiptype() {
        return equiptype;
    }

    public void setEquiptype(String equiptype) {
        this.equiptype = equiptype;
    }

    public String getLinecd() {
        return linecd;
    }

    public void setLinecd(String linecd) {
        this.linecd = linecd;
    }

    public double getVib() {
        return vib;
    }

    public void setVib(double vib) {
        this.vib = vib;
    }

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public double getPress() {
        return press;
    }

    public void setPress(double press) {
        this.press = press;
    }

    public int getRunhr() {
        return runhr;
    }

    public void setRunhr(int runhr) {
        this.runhr = runhr;
    }

    public int getYmd() {
        return ymd;
    }

    public void setYmd(int ymd) {
        this.ymd = ymd;
    }

    public String getOprid() {
        return oprid;
    }

    public void setOprid(String oprid) {
        this.oprid = oprid;
    }

    public String getAlert() {
        return alert;
    }

    public void setAlert(String alert) {
        this.alert = alert;
    }

    public String getInspflg() {
        return inspflg;
    }

    public void setInspflg(String inspflg) {
        this.inspflg = inspflg;
    }
}
