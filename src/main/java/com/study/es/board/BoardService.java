package com.study.es.board;

import com.study.es.board.dto.BoardReqDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BoardService {

	@Autowired
	private BoardRepository boardRepository;
	@Autowired
	private BoardDocumentRepository boardDocumentRepository;

	public Page<BoardDocument> getBoards(Pageable pageable, String category, String keyword) {

		if (category != null && keyword != null) {
			switch (category) {
				case "title_content":
					return boardDocumentRepository.findByKeyword(keyword, pageable);
				case "title":
					return boardDocumentRepository.findByTitle(keyword, pageable);
				case "content":
					return boardDocumentRepository.findByContent(keyword, pageable);
				case "writer":
					return boardDocumentRepository.findByWriter(keyword, pageable);
			}
		}

		return boardDocumentRepository.findAll(pageable);
	}

	public Board getBoard(Long boardNo) {
		return boardRepository.findById(boardNo).get();
	}

	public Board writeBoard(BoardReqDTO requestDTO) {
		Board board = boardRepository.save(requestDTO.toEntity());
		requestDTO.setBoardNo(board.getBoardNo());
		requestDTO.setUpdateDate(board.getUpdateDate());
		boardDocumentRepository.save(requestDTO.toDocument());

		return board;
	}
}
