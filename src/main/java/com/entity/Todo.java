package com.entity;

import java.util.Date;
import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.databind.annotation.EnumNaming;

import io.micrometer.common.lang.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@EntityListeners(AuditingEntityListener.class)
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Todo")
public class Todo {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@Nullable
	private String title;

	@Size(min=2,message="description is small")
	private String description;
	
	@CreatedDate
	@Temporal(TemporalType.DATE)
	private Date createdDate;
	
	@Enumerated(EnumType.STRING)
	private StatusVal status=StatusVal.Pending;
	
	@Email(message="email should be valid")
	private String email;
	public enum StatusVal{
		Pending,
		In_Progress,
		Completed
	}
}
