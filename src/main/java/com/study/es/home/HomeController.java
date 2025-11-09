package com.study.es.home;

import com.study.es.board.Board;
import com.study.es.board.BoardService;
import com.study.es.board.dto.BoardReqDTO;
import com.study.es.board.dto.BoardResDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

	@Autowired
	private BoardService boardService;

	@GetMapping("/")
	public String index(Model model, Pageable pageable, String category, String keyword) {
		Page page = boardService.getBoards(pageable, category, keyword);

		int totalPages = page.getTotalPages();
		int currentPage = page.getNumber() + 1;
		int pageWindow = page.getNumber() / 5;
		int startPage = pageWindow * 5 + 1;
		int endPage = Math.min(startPage + 4, totalPages);


		model.addAttribute("page", page);
		model.addAttribute("currentPage", currentPage);
		model.addAttribute("startPage", startPage);
		model.addAttribute("endPage", endPage);
		model.addAttribute("totalPages", totalPages);

		return "index";
	}

	@GetMapping("/{boardNum}")
	public String detail(Model model, Pageable pageable, @PathVariable Long boardNum) {
		BoardResDTO responseDTO = BoardResDTO.of(boardService.getBoard(boardNum)) ;

		model.addAttribute("board", responseDTO);

		return "post";
	}

	@GetMapping("/write")
	public String write() {
		return "write";
	}

	@PostMapping("/write")
	public String write(Model model, BoardReqDTO requestDTO) {
		Board board = boardService.writeBoard(requestDTO);

		BoardResDTO responseDTO = BoardResDTO.of(board);
		model.addAttribute("board", responseDTO);

		return "post";
	}
}
