<%@ page language="java" contentType="text/csv; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="org.hibernate.*" %>
<%@ page import="com.divesh.util.HibernateUtil" %>

<%
    // CSV download headers
    response.setHeader("Content-Disposition", "attachment; filename=grievance_master_report.csv");

    // CSV column header
    out.println("Grievance ID,Description,Created Date,Status,User,Category,Department,Assigned Employee");

    Session session1 = null;
    Transaction tx = null;

    try {
        session1 = HibernateUtil.getSessionFactory().openSession();
        tx = session1.beginTransaction();

        String hql =
        	    "select g.gid, g.description, g.dateCreated, g.status, " +
        	    "s.name, c.name, d.name, e.name " +
        	    "from Grievance g " +
        	    "join g.student s " +
        	    "join g.category c " +
        	    "join g.department d " +
        	    "left join g.employee e " +
        	    "where g.isDeleted = false " +
        	    "order by g.dateCreated desc";



        Query query = session1.createQuery(hql);
        List<Object[]> list = query.list();

        for (Object[] row : list) {

            // Handle commas safely by wrapping in quotes
            out.println(
                "\"" + row[0] + "\"," +
                "\"" + row[1] + "\"," +
                "\"" + row[2] + "\"," +
                "\"" + row[3] + "\"," +
                "\"" + row[4] + "\"," +
                "\"" + row[5] + "\"," +
                "\"" + row[6] + "\"," +
                "\"" + (row[7] != null ? row[7] : "Not Assigned") + "\""
            );
        }

        tx.commit();

    } catch (Exception e) {
        if (tx != null) tx.rollback();
        out.println("ERROR," + e.getMessage());
    } finally {
        if (session1 != null) session1.close();
    }
%>
