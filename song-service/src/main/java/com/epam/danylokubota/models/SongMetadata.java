package com.epam.danylokubota.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SongMetadata {
    @Id
    private Long id;
    @Column
    private String name;
    @Column
    private String artist;
    @Column
    private String album;
    @Column
    private String year;
    @Column
    private String duration;

}
