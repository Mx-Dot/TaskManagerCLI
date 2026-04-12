package me.mason.jelloapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "refresh_token")
public class RefreshToken {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Column(nullable = false, unique = true, length = 512)
    private String token;

    @Getter
    @Column(nullable = false)
    private Instant expiryDate;

    @Getter
    @Setter
    @Column(nullable = false)
    private boolean revoked;

    @Getter
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, referencedColumnName = "id")
    private AppUser user;

    protected RefreshToken() {
    }

    public RefreshToken(String token, Instant expiryDate, AppUser user) {
        this.token = token;
        this.expiryDate = expiryDate;
        this.revoked = false;
        this.user = user;
    }

    public boolean isExpired() {
        return Instant.now().isAfter(expiryDate);
    }
}
