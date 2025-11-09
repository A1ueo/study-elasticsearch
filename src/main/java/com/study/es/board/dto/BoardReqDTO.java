package com.study.es.board.dto;

import com.study.es.board.Board;
import com.study.es.board.BoardDocument;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class BoardReqDTO {

	private Long boardNo;
	private String title;
	private String content;
	private String writer;
	private LocalDateTime updateDate;

	public Board toEntity() {
		return Board.builder()
				.boardNo(boardNo)
				.title(title)
				.content(content)
				.writer(writer)
				.build();
	}

	public BoardDocument toDocument() {
		return BoardDocument.builder()
				.boardNo(boardNo)
				.title(title)
				.content(content)
				.writer(writer)
				.updateDate(updateDate)
				.build();
	}
}
