package it.intume.ruteapi.db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "poi")
public class Poi {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "poi_no", nullable = false)
	private Long id;

	@Column(name = "name", nullable = false, length = Integer.MAX_VALUE)
	private String name;

	@Column(name = "location", length = Integer.MAX_VALUE)
	private String location;

	@Column(name = "gps_lat", precision = 9, scale = 6)
	private BigDecimal gpsLat;

	@Column(name = "gps_lon", precision = 9, scale = 6)
	private BigDecimal gpsLon;

	@ColumnDefault("now()")
	@Column(name = "created_at", nullable = false)
	private OffsetDateTime createdAt;


}