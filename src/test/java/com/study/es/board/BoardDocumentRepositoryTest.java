package com.study.es.board;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class BoardDocumentRepositoryTest {

	@Autowired
	BoardDocumentRepository boardDocumentRepository;

	@Test
	void insertBoardDocument()
	{
		List<BoardDocument> list = new ArrayList<>();

		for (long i = 0; i < 60; i++) {
			BoardDocument board = new BoardDocument();
			board.setBoardNo(i);
			board.setTitle("title" + i);
			board.setContent("content" + i);
			board.setWriter("writer" + i);

			list.add(board);
		}

		boardDocumentRepository.saveAll(list);
	}
}