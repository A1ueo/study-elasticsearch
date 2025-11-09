package com.study.es.board;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table @Entity
public class Board {

	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long boardNo;
	private String title;
	@Lob
	private String content;
	private String writer;
	@CreationTimestamp
	private LocalDateTime creationDate;
	@UpdateTimestamp
	private LocalDateTime updateDate;
}
