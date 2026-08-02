#!/usr/bin/env python3
"""
Generates:
  - equip_readings_daily.csv : input readings (one row per equipment, per day)
  - expected_alerts.csv      : golden output (the alert level EquipAlertJudge
                                 should produce for each reading)

This re-implements the EXACT business rules found in
batch/src/main/java/com/example/equipbatch/EquipAlertJudge.java.
Keep this file and the Java class in sync; it is the source of truth for the
"does the migrated code behave identically" regression check.

Input columns: equipno,equiptype,linecd,vib,temp,press,runhr,ymd,oprid
  equiptype: 'M' = motor, 'C' = compressor, other = default
  vib   = vibration velocity, mm/s
  temp  = temperature, degC (motor only; ignored for others)
  press = discharge pressure, MPa (compressor only; ignored for others)
  runhr = cumulative runtime hours since last maintenance (motor only)
"""
import csv
import os

RECORDS = [
    # equipno, equiptype, linecd, vib, temp, press, runhr, ymd, oprid
    ("EQ000001", "M", "L01", 3.0, 80.0, 0.00, 5000, 20260701, "SUZUK1"),
    ("EQ000002", "M", "L01", 5.0, 80.0, 0.00, 5000, 20260701, "SUZUK1"),
    ("EQ000003", "M", "L01", 5.0, 80.0, 0.00, 8500, 20260701, "TANAK1"),
    ("EQ000004", "M", "L02", 7.5, 80.0, 0.00, 3000, 20260701, "SUZUK1"),
    ("EQ000005", "M", "L02", 2.0, 97.0, 0.00, 3000, 20260701, "SUZUK1"),
    ("EQ000006", "M", "L02", 4.5, 80.0, 0.00, 9000, 20260701, "YAMAD1"),
    ("EQ000007", "C", "L03", 2.0, 0.0, 1.05, 0, 20260702, "TANAK1"),
    ("EQ000008", "C", "L03", 3.5, 0.0, 1.05, 0, 20260702, "TANAK1"),
    ("EQ000009", "C", "L03", 5.5, 0.0, 1.05, 0, 20260702, "YAMAD1"),
    ("EQ000010", "C", "L04", 2.0, 0.0, 1.35, 0, 20260702, "SUZUK1"),
    ("EQ000011", "C", "L04", 3.0, 0.0, 1.05, 0, 20260702, "YAMAD1"),
    ("EQ000012", "X", "L05", 2.0, 0.0, 0.00, 0, 20260703, "TANAK1"),
    ("EQ000013", "X", "L05", 4.0, 0.0, 0.00, 0, 20260703, "TANAK1"),
    ("EQ000014", "X", "L05", 6.5, 0.0, 0.00, 0, 20260703, "YAMAD1"),
]


def judge(rec):
    """Mirrors EquipAlertJudge.judge() exactly."""
    (equipno, equiptype, linecd, vib, temp, press, runhr, ymd, oprid) = rec

    inspflg = "N"
    if equiptype == "M":
        if vib > 7.1:
            alert = "STOP"
        elif temp > 95.0:
            alert = "STOP"
        elif runhr > 8000 and vib > 4.5:
            alert = "CRITICAL"
        elif vib > 4.5:
            alert = "WARNING"
        else:
            alert = "NORMAL"
    elif equiptype == "C":
        if press > 1.20:
            alert = "STOP"
            inspflg = "Y"
        elif vib > 5.0:
            alert = "CRITICAL"
        elif vib > 3.0:
            alert = "WARNING"
        else:
            alert = "NORMAL"
    else:
        if vib > 6.0:
            alert = "CRITICAL"
        elif vib > 3.5:
            alert = "WARNING"
        else:
            alert = "NORMAL"

    return {
        "equipno": equipno,
        "equiptype": equiptype,
        "alert": alert,
        "inspflg": inspflg,
    }


def main():
    here = os.path.dirname(os.path.abspath(__file__))
    csv_in = os.path.join(here, "equip_readings_daily.csv")
    csv_out = os.path.join(here, "expected_alerts.csv")

    with open(csv_in, "w", newline="\n") as f:
        w = csv.writer(f, lineterminator="\n")
        w.writerow(["equipno", "equiptype", "linecd", "vib", "temp", "press", "runhr", "ymd", "oprid"])
        for r in RECORDS:
            w.writerow(r)

    with open(csv_out, "w", newline="\n") as f:
        w = csv.DictWriter(f, fieldnames=["equipno", "equiptype", "alert", "inspflg"], lineterminator="\n")
        w.writeheader()
        for r in RECORDS:
            w.writerow(judge(r))

    print(f"Wrote {csv_in} ({len(RECORDS)} records)")
    print(f"Wrote {csv_out}")


if __name__ == "__main__":
    main()
