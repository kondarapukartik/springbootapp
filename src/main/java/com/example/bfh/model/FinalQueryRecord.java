package com.example.bfh.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class FinalQueryRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String regNo;
    private Integer questionNumber;

    @Lob
    private String finalQuery;

    private Instant createdAt = Instant.now();

    public FinalQueryRecord() {}

    public FinalQueryRecord(String regNo, Integer questionNumber, String finalQuery) {
        this.regNo = regNo;
        this.questionNumber = questionNumber;
        this.finalQuery = finalQuery;
    }

    public Long getId() { return id; }
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public Integer getQuestionNumber() { return questionNumber; }
    public void setQuestionNumber(Integer questionNumber) { this.questionNumber = questionNumber; }

    public String getFinalQuery() { return finalQuery; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
