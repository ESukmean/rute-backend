package it.intume.ruteapi.db.entity;

import it.intume.ruteapi.dto.auth.RegisterRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "app_user")
@NoArgsConstructor
@AllArgsConstructor
public class AppUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_no", nullable = false)
	private Long id;

	@ColumnDefault("0")
	@Column(name = "privilege", nullable = false)
	private Short privilege;

	@Column(name = "deleted_at")
	private OffsetDateTime deletedAt;

	@ColumnDefault("now()")
	@Column(name = "updated_at", nullable = false)
	private OffsetDateTime updatedAt;

	@ColumnDefault("now()")
	@Column(name = "created_at", nullable = false)
	private OffsetDateTime createdAt;

	public static AppUser from(RegisterRequest req) {
		return new AppUser(null, (short) 0, null, OffsetDateTime.now(), OffsetDateTime.now());
	}
}