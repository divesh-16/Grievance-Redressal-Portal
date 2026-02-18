package com.divesh.entities;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.Where;

import com.divesh.constants.Status;

@Entity(name="Grievance")
@SQLDelete(sql = "UPDATE grievance SET is_deleted = true, deleted_at = now() WHERE gid = ?")
@Where(clause = "is_deleted = false")
public class Grievance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer gid;

    private String description;

    @ManyToOne
    @JoinColumn(name="sid")
    private Student student;

    @ManyToOne
    @JoinColumn(name="categoryId")
    private Category category;

    @ManyToOne
    @JoinColumn(name="deptId")
    private Department department;

    @ManyToOne
    @JoinColumn(name="empId")
    private Employee employee;

    @OneToMany(mappedBy = "grievance",fetch = FetchType.LAZY )
    private List<GrievanceActionLog> grievanceActionLogs;
    
    @OneToMany(mappedBy = "grievance",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY )
    private List<GrievanceAttachments> attachments;

    @Column(name="DATE_CREATED")
    @CreationTimestamp
    private LocalDateTime dateCreated;

    @Column(name="DATE_UPDATED")
    @UpdateTimestamp
    private LocalDateTime lastUpdated;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Status status = Status.OPEN;
    
    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted = false;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;
    
    @Column(name = "sla_breached", nullable = false)
    private boolean slaBreached = false;

    
	public Integer getGid() {
		return gid;
	}

	public void setGid(Integer gid) {
		this.gid = gid;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public List<GrievanceActionLog> getGrievanceActionLog() {
		return grievanceActionLogs;
	}

	public void setGrievanceActionLog(List<GrievanceActionLog> grievanceActionLogs) {
		this.grievanceActionLogs = grievanceActionLogs;
	}

	public LocalDateTime getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(LocalDateTime dateCreated) {
		this.dateCreated = dateCreated;
	}

	public LocalDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public List<GrievanceActionLog> getGrievanceActionLogs() {
		return grievanceActionLogs;
	}

	public void setGrievanceActionLogs(List<GrievanceActionLog> grievanceActionLogs) {
		this.grievanceActionLogs = grievanceActionLogs;
	}

	public List<GrievanceAttachments> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<GrievanceAttachments> attachments) {
		this.attachments = attachments;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public LocalDateTime getDeletedAt() {
		return deletedAt;
	}

	public void setDeletedAt(LocalDateTime deletedAt) {
		this.deletedAt = deletedAt;
	}
	
	public boolean isSlaBreached() {
        return slaBreached;
    }

    public void setSlaBreached(boolean slaBreached) {
        this.slaBreached = slaBreached;
    }
		
}
