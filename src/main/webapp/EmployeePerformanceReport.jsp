<%@ page language="java" contentType="text/csv; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="java.time.*" %>
<%@ page import="org.hibernate.*" %>
<%@ page import="com.divesh.constants.Status" %>
<%@ page import="com.divesh.entities.*" %>
<%@ page import="com.divesh.util.HibernateUtil" %>

<%
    // CSV download header
    response.setHeader(
        "Content-Disposition",
        "attachment; filename=employee_performance_report.csv"
    );

    // CSV header row
    out.println(
        "Employee ID,Employee Name,Department," +
        "Total Assigned,Resolved,Pending,SLA Breached,Avg Resolution Time (hrs)"
    );

    Session session1 = null;

    try {
        session1 = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select e.empId, e.name, d.name, g.gid, g.dateCreated, g.lastUpdated, c.slaHours, g.status " +
            "from Employee e " +
            "join e.department d " +
            "left join e.grievances g " +
            "left join g.category c " +
            "where e.empId is not null";

        Query query = session1.createQuery(hql);
        List<Object[]> rows = query.list();

        Map<Integer, Map<String, Object>> empMap = new HashMap<>();

        LocalDateTime now = LocalDateTime.now();

        for (Object[] r : rows) {

            Integer empId = (Integer) r[0];
            String empName = (String) r[1];
            String deptName = (String) r[2];
            Integer gid = (Integer) r[3];
            LocalDateTime created = (LocalDateTime) r[4];
            LocalDateTime updated = (LocalDateTime) r[5];
            Integer slaHours = (Integer) r[6];
            Status status = (Status) r[7];

            empMap.putIfAbsent(empId, new HashMap<>());
            Map<String, Object> data = empMap.get(empId);

            data.putIfAbsent("name", empName);
            data.putIfAbsent("dept", deptName);
            data.putIfAbsent("total", 0);
            data.putIfAbsent("resolved", 0);
            data.putIfAbsent("pending", 0);
            data.putIfAbsent("breach", 0);
            data.putIfAbsent("resTime", 0L);

            if (gid != null) {
                data.put("total", (int) data.get("total") + 1);

                if (status == Status.RESOLVED || status == Status.CLOSED) {
                    data.put("resolved", (int) data.get("resolved") + 1);

                    if (updated != null) {
                        long hours =
                            Duration.between(created, updated).toHours();
                        data.put(
                            "resTime",
                            (long) data.get("resTime") + hours
                        );
                    }
                } else {
                    data.put("pending", (int) data.get("pending") + 1);
                }

                if (slaHours != null) {
                    LocalDateTime deadline = created.plusHours(slaHours);
                    if (now.isAfter(deadline)) {
                        data.put("breach", (int) data.get("breach") + 1);
                    }
                }
            }
        }

        // Write CSV rows
        for (Integer empId : empMap.keySet()) {

            Map<String, Object> d = empMap.get(empId);

            int total = (int) d.get("total");
            int resolved = (int) d.get("resolved");
            long resTime = (long) d.get("resTime");

            long avgTime =
                resolved > 0 ? (resTime / resolved) : 0;

            out.println(
                empId + "," +
                d.get("name") + "," +
                d.get("dept") + "," +
                total + "," +
                resolved + "," +
                d.get("pending") + "," +
                d.get("breach") + "," +
                avgTime
            );
        }

    } catch (Exception e) {
        out.println("ERROR," + e.getMessage());
    } finally {
        if (session1 != null) session1.close();
    }
%>
