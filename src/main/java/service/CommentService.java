package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dao.CommentDAO;
import vo.CommentVO;

@Service
public class CommentService {
	
	@Autowired
	private CommentDAO commentDAO;
	
	public List<CommentVO> selectList(Integer boardId){
		return commentDAO.selectList(boardId);
	}
	
	public void insert(CommentVO commentVO) {
		commentDAO.insert(commentVO);
	}
	
	public void update(CommentVO commentVO) {
		commentDAO.update(commentVO);
	}
	
	public void delete(Integer id) {
		commentDAO.delete(id);
	}

}
