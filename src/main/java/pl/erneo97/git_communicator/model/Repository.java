package pl.erneo97.git_communicator.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "repositories")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Repository {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    private String description;
    private String cloneUrl;
    private Long stars;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public static String createFullName(String owner, String repo) {
        return String.format("%s/%s", owner, repo);
    }

    public void update(String fullName, String description, String cloneUrl, Long stars, LocalDateTime createdAt) {
        this.fullName = fullName;
        this.description = description;
        this.cloneUrl = cloneUrl;
        this.stars = stars;
        this.createdAt = createdAt;
    }
}
