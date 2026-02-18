package com.divesh.entities;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.CreationTimestamp;

import com.divesh.constants.Action;
import com.divesh.constants.Status;

@Entity(name="GrievanceActionLog")
public class GrievanceActionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer actionId;

    @ManyToOne
    @JoinColumn(name = "gid", nullable = false)
    private Grievance grievance;


    @ManyToOne
    @JoinColumn(name="empId")
    private Employee employee;

    private String oldStatus;
    private String newStatus;

 
    @Column(nullable=false)
    private String action = Status.CREATED.toString();

    @Column(name="DATE_CREATED")
    @CreationTimestamp
    private LocalDateTime dataCreated;

	public Integer getActionId() {
		return actionId;
	}

	public void setActionId(Integer actionId) {
		this.actionId = actionId;
	}

	public Grievance getGrievance() {
		return grievance;
	}

	public void setGrievance(Grievance grievance) {
		this.grievance = grievance;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public String getOldStatus() {
		return oldStatus;
	}

	public void setOldStatus(String oldStatus) {
		this.oldStatus = oldStatus;
	}

	public String getNewStatus() {
		return newStatus;
	}

	public void setNewStatus(String newStatus) {
		this.newStatus = newStatus;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public LocalDateTime getDataCreated() {
		return dataCreated;
	}

	public void setDataCreated(LocalDateTime dataCreated) {
		this.dataCreated = dataCreated;
	}

    
}

