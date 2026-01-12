package it.intume.ruteapi.db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.Map;

@Getter
@Setter
@Entity
@Table(name = "route")
public class Route {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "route_no", nullable = false)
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

	@ColumnDefault("'{}'")
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "routes", nullable = false)
	private Map<String, Object> routes;

	@Column(name = "updated_at")
	private OffsetDateTime updatedAt;

	@ColumnDefault("now()")
	@Column(name = "created_at", nullable = false)
	private OffsetDateTime createdAt;

	@Column(name = "deleted_at")
	private OffsetDateTime deletedAt;


}