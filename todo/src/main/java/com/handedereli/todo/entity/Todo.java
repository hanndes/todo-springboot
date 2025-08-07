package com.handedereli.todo.entity;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;

import javax.print.attribute.standard.MediaSize;

@Data
@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(name = "completed")
    private boolean completed = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist //Nesne veritabanına ilk kez kaydedilmeden hemen önce bu metot çalışır.
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now(); //İlk kayıt sırasında her ikisi de aynı zaman damgasına sahip olur.
    }

    @PreUpdate //Nesne veritabanında güncellenmeden hemen önce bu metot çalışır.
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }



}
