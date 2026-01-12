package it.intume.ruteapi.db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "reel")
public class Reel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "reel_no", nullable = false)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_no", nullable = false)
	private AppUser userNo;

	@Column(name = "title", nullable = false, length = Integer.MAX_VALUE)
	private String title;

	@Column(name = "comment", length = Integer.MAX_VALUE)
	private String comment;

	@ColumnDefault("false")
	@Column(name = "is_public", nullable = false)
	private Boolean isPublic;

	@Column(name = "video_url", length = Integer.MAX_VALUE)
	private String videoUrl;

	@Column(name = "updated_at")
	private OffsetDateTime updatedAt;

	@ColumnDefault("now()")
	@Column(name = "created_at", nullable = false)
	private OffsetDateTime createdAt;

	@Column(name = "deleted_at")
	private OffsetDateTime deletedAt;


}