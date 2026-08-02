package com.example.equipweb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class EquipListAction extends Action {

    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        String linecd = request.getParameter("linecd");

        Class.forName("com.mysql.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://10.20.30.40:3306/equipdb", "equip_web", "equip_web_pw");
        Statement st = con.createStatement();

        String sql = "SELECT equipno, equiptype, alert, ymd FROM equip_alert WHERE linecd = '" + linecd + "'";
        ResultSet rs = st.executeQuery(sql);

        Vector rows = new Vector();
        while (rs.next()) {
            Vector row = new Vector();
            row.addElement(rs.getString("equipno"));
            row.addElement(rs.getString("equiptype"));
            row.addElement(rs.getString("alert"));
            row.addElement(rs.getString("ymd"));
            rows.addElement(row);
        }
        rs.close();
        st.close();
        con.close();

        request.setAttribute("equipRows", rows);
        return mapping.findForward("success");
    }
}
