package it.intume.ruteapi.db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tag")
public class Tag {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tag_no", nullable = false)
	private Long id;

	@Column(name = "tag_name", nullable = false, length = Integer.MAX_VALUE)
	private String tagName;


}