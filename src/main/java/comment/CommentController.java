package comment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CommentController {
	
	@Autowired
	private CommentService commentService;
	
	@PostMapping("/comment/insert")
	public String insert(@ModelAttribute CommentBean CommentBean) {
		commentService.insert(CommentBean);
		return "redirect:/board/detail?id=" + CommentBean.getBoardId();
	}
	
	@PostMapping("/comment/update")
	public String update(@ModelAttribute CommentBean CommentBean) {
		commentService.update(CommentBean);
		return "redirect:/board/detail?id=" + CommentBean.getBoardId();	
	}
	
	@PostMapping("/comment/delete")
	public String delete(@ModelAttribute CommentBean CommentBean) {
		commentService.delete(CommentBean.getId());
		return "redirect:/board/detail?id=" + CommentBean.getBoardId();
	}
}
