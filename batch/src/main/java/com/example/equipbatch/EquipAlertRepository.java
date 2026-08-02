package com.example.equipbatch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Vector;

public class EquipAlertRepository {

    private static final String URL = "jdbc:mysql://10.20.30.40:3306/equipdb";
    private static final String USER = "equip_batch";
    private static final String PASS = "equip_batch_pw";

    public void insertAll(Vector<EquipReading> readings) throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Statement st = con.createStatement();
        for (int i = 0; i < readings.size(); i++) {
            EquipReading r = readings.elementAt(i);
            String sql = "INSERT INTO equip_alert (equipno, equiptype, alert, inspflg, ymd, oprid) VALUES ('"
                    + r.equipno + "', '" + r.equiptype + "', '" + r.alert + "', '" + r.inspflg + "', "
                    + r.ymd + ", '" + r.oprid + "')";
            st.executeUpdate(sql);
        }
        st.close();
        con.close();
    }
}
