package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dao.BoardDAO;
import dao.CommentDAO;
import vo.BoardVO;

@Service
public class BoardService {
	
	@Autowired
	private BoardDAO boardDAO;
	
	@Autowired 
	private CommentDAO commentDAO;
	
	public List<BoardVO> selectList(){
		return boardDAO.selectList();
	}
	
	public BoardVO selectOne(Integer id) {
		return boardDAO.selectOne(id);
	}
	
	public void insert(BoardVO boardVO) {
		boardDAO.insert(boardVO);
	}
	
	public void update(BoardVO boardVO) {
		boardDAO.update(boardVO);
	}
	
	public void increaseLike(Integer id) {
		boardDAO.increaseLike(id);
	}
	
	// 삭제 순서 중요 댓글 → 게시글
	@Transactional
	public void delete(Integer id) {
		commentDAO.deleteByBoardId(id);
		boardDAO.delete(id);
	}
	
	
}
