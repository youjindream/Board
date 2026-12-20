package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import service.BoardService;
import service.CommentService;
import vo.BoardVO;
import vo.CommentVO;

@Controller
public class BoardController {

	@Autowired
	private BoardService boardService;
	
	@Autowired
	private CommentService commentService;

	/*
	 * Model : Controller → JSP
	 * @ModelAttribute : JSP → Controller
	 * @RequestParam : JSP → Controller
	 */

	// Model model : JSP에 데이터를 전달하기 위한 객체
	// model.addAttribute(JSP에서 사용할 데이터 이름, JSP에 전달할 실제 데이터) ex) ${boardList}
	// return "이름" : JSP 화면 이름 ex) boardList.jsp
	@GetMapping("/board/list") // http://localhost:8080/board/list
	public String selectList(Model model) {
		List<BoardVO> boardList = boardService.selectList();
		model.addAttribute("boardList", boardList);
		return "boardList";
	}
	
	// @RequestParam("id") : JSP에서 전달한 name이 id인 값 가져오기
	@GetMapping("/board/detail")
	public String selectDetail(@RequestParam("id") Integer id, Model model) {
		BoardVO boardVO = boardService.selectOne(id);
		List<CommentVO> commentList = commentService.selectList(id);
		model.addAttribute("boardOne", boardVO);
		model.addAttribute("commentList", commentList);
		return "boardDetail";
	}

	// @ModelAttribute : JSP에서 전달한 데이터를 VO 객체에 자동으로 담음
	// redirect: 브라우저가 해당 URL로 다시 요청하도록 하는 방식
	@PostMapping("/board/insert")
	public String insert(@ModelAttribute BoardVO board) {
		boardService.insert(board);
		return "redirect:/board/list";
	}
	
	@PostMapping("/board/increaseLike")
	public String increaseLike(@RequestParam("id") Integer id) {
		boardService.increaseLike(id);
		return "redirect:/board/detail?id=" + id;
	}

	@PostMapping("/board/update")
	public String update(@ModelAttribute BoardVO board) {
		boardService.update(board);
		return "redirect:/board/detail?id=" + board.getId();
	}

	@PostMapping("/board/delete")
	public String delete(@RequestParam("id") Integer id) {
		boardService.delete(id);
		return "redirect:/board/list";
	}

}
