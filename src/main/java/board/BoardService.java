package board;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

public interface BoardService {

	List<BoardBean> selectList();

	BoardBean selectOne(Integer id);

	void insert(BoardBean BoardBean);

	void update(BoardBean BoardBean);

	void increaseLike(Integer id);

	// 삭제 순서 중요 댓글 → 게시글
	void delete(Integer id);

}