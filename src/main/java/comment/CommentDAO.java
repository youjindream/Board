package comment;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class CommentDAO {

	@Autowired
	private SqlSessionTemplate sqlSession;
	
	public List<CommentBean> selectList(Integer boardId) {
		return sqlSession.selectList("comment.selectList", boardId);
	}
	
	public void insert(CommentBean comment) {
		sqlSession.insert("comment.insert", comment);
	}
	
	public void update(CommentBean comment) {
		sqlSession.update("comment.update", comment);
	}
	
	public void delete(Integer id) {
		sqlSession.delete("comment.delete", id);
	}
	
	public void deleteByBoardId(Integer boardId) {
		sqlSession.delete("comment.deleteByBoardId", boardId);
	}
}
