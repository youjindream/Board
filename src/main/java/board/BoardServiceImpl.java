package board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import comment.CommentDAO;

@Service
public class BoardServiceImpl implements BoardService {
	
	@Autowired
	private BoardDAO boardDAO;
	
	@Autowired 
	private CommentDAO commentDAO;
	
	@Override
	public List<BoardBean> selectList(){
		return boardDAO.selectList();
	}
	
	@Override
	public BoardBean selectOne(Integer id) {
		return boardDAO.selectOne(id);
	}
	
	@Override
	public void insert(BoardBean BoardBean) {
		boardDAO.insert(BoardBean);
	}
	
	@Override
	public void update(BoardBean BoardBean) {
		boardDAO.update(BoardBean);
	}
	
	@Override
	public void increaseLike(Integer id) {
		boardDAO.increaseLike(id);
	}
	
	// 삭제 순서 중요 댓글 → 게시글
	@Override
	@Transactional
	public void delete(Integer id) {
		commentDAO.deleteByBoardId(id);
		boardDAO.delete(id);
	}
	
	
}
