package itsincom.matt.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "service")
@Setter
@Getter
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vehicle")
    private Vehicle vehicle;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "arrival_at")
    private OffsetDateTime arrivalAt;

    @Column(name = "started_at")
    private OffsetDateTime startedAt;

    @Column(name = "finished_at")
    private OffsetDateTime finishedAt;

    @Column(name = "delivered_at")
    private OffsetDateTime deliveredAt;

}
