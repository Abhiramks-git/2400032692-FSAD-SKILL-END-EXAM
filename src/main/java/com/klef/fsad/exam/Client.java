package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name = "fsadexam")
public class Client{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "date")
    private String date;
    
    @Column(name = "status")
    private String status;

    // Constructors
    public Client() {}
    
    public Client(String name, String date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}


}