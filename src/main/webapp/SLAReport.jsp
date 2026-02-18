<%@ page language="java" contentType="text/csv; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="java.time.*" %>
<%@ page import="org.hibernate.*" %>
<%@ page import="com.divesh.constants.Status" %>
<%@ page import="com.divesh.entities.*" %>
<%@ page import="com.divesh.util.HibernateUtil" %>


<%
    // Force CSV download
    response.setHeader(
        "Content-Disposition",
        "attachment; filename=sla_compliance_report.csv"
    );

    // CSV Header
    out.println(
        "Grievance ID,Created Date,Category,SLA Hours,SLA Deadline," +
        "Current Status,SLA Status,Assigned Employee"
    );

    Session session1 = null;

    try {
        session1 = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select g.gid, g.dateCreated, c.name, c.slaHours, g.status, e.name " +
            "from Grievance g " +
            "join g.category c " +
            "left join g.employee e " +
            "where g.isDeleted = false";

        Query query = session1.createQuery(hql);
        List<Object[]> list = query.list();

        LocalDateTime now = LocalDateTime.now();

        for (Object[] row : list) {

            Integer gid = (Integer) row[0];
            LocalDateTime created = (LocalDateTime) row[1];
            String category = (String) row[2];
            Integer slaHours = (Integer) row[3];
            Status status = (Status) row[4];
            String empName = (String) row[5];

            LocalDateTime deadline = created.plusHours(slaHours);

            String slaStatus =
                now.isAfter(deadline) ? "BREACHED" : "WITHIN SLA";

            out.println(
                gid + "," +
                created + "," +
                category + "," +
                slaHours + "," +
                deadline + "," +
                status + "," +
                slaStatus + "," +
                (empName != null ? empName : "Unassigned")
            );
        }

    } catch (Exception e) {
        out.println("ERROR," + e.getMessage());
    } finally {
        if (session1 != null) {
            session1.close();
        }
    }
%>
