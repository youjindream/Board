package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import service.CommentService;
import vo.CommentVO;

@Controller
public class CommentController {
	
	@Autowired
	private CommentService commentService;
	
	@PostMapping("/comment/insert")
	public String insert(@ModelAttribute CommentVO commentVO) {
		commentService.insert(commentVO);
		return "redirect:/board/detail?id=" + commentVO.getBoardId();
	}
	
	@PostMapping("/comment/update")
	public String update(@ModelAttribute CommentVO commentVO) {
		commentService.update(commentVO);
		return "redirect:/board/detail?id=" + commentVO.getBoardId();	
	}
	
	@PostMapping("/comment/delete")
	public String delete(@ModelAttribute CommentVO commentVO) {
		commentService.delete(commentVO.getId());
		return "redirect:/board/detail?id=" + commentVO.getBoardId();
	}
}
