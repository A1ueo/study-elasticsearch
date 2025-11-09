package com.study.es.board;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class BoardRepositoryTest {

	@Autowired
	BoardRepository boardRepository;

	@Test
	void insertBoard() {
		List<Board> list = new ArrayList<>();

		for (int i = 0; i < 60; i++) {
			Board board = new Board();
			board.setTitle("title" + i);
			board.setContent("content" + i);
			board.setWriter("writer" + i);

			list.add(board);
		}

		boardRepository.saveAll(list);
	}
}