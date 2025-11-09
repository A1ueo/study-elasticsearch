package com.study.es.board.dto;

import com.study.es.board.Board;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class BoardResDTO {

	private Long boardNo;
	private String title;
	private String content;
	private String writer;
	private LocalDateTime updateDate;

	public static BoardResDTO of(Board board) {
		return BoardResDTO.builder()
				.boardNo(board.getBoardNo())
				.title(board.getTitle())
				.content(board.getContent())
				.writer(board.getWriter())
				.updateDate(board.getUpdateDate())
				.build();
	}
}
