package it.intume.ruteapi.db.entity;

import it.intume.ruteapi.dto.auth.RegisterRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "user_profile")
@AllArgsConstructor
@RequiredArgsConstructor
public class UserProfile {
	@Id
	@Column(name = "user_no", nullable = false)
	private Long id;

	@MapsId
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JoinColumn(name = "user_no", nullable = false)
	private AppUser appUser;

	@Column(name = "lgn_email", nullable = false, length = Integer.MAX_VALUE)
	private String lgnEmail;

	@Column(name = "password_hash", nullable = false, length = Integer.MAX_VALUE)
	private String passwordHash;

	@Column(name = "nickname", nullable = false, length = Integer.MAX_VALUE)
	private String nickname;

	@Column(name = "last_login_at")
	private OffsetDateTime lastLoginAt;

	@ColumnDefault("now()")
	@Column(name = "updated_at", nullable = false)
	private OffsetDateTime updatedAt;

	public static UserProfile from(AppUser ref, RegisterRequest req) {
		return new UserProfile(null, ref, req.email(), req.password(), req.nickname(), OffsetDateTime.now(),
				OffsetDateTime.now());
	}
}