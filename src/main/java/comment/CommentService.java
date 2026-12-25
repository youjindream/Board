package comment;

import java.util.List;

public interface CommentService {

	List<CommentBean> selectList(Integer boardId);

	void insert(CommentBean CommentBean);

	void update(CommentBean CommentBean);

	void delete(Integer id);

}