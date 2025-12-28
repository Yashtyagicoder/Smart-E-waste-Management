package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "request_images")
public class RequestImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "request_id", nullable = false)
    private EwasteRequest request;

    public RequestImage() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public EwasteRequest getRequest() { return request; }
    public void setRequest(EwasteRequest request) { this.request = request; }
}
