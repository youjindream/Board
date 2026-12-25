package comment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {
	
	@Autowired
	private CommentDAO commentDAO;
	
	@Override
	public List<CommentBean> selectList(Integer boardId){
		return commentDAO.selectList(boardId);
	}
	
	@Override
	public void insert(CommentBean CommentBean) {
		commentDAO.insert(CommentBean);
	}
	
	@Override
	public void update(CommentBean CommentBean) {
		commentDAO.update(CommentBean);
	}
	
	@Override
	public void delete(Integer id) {
		commentDAO.delete(id);
	}

}
