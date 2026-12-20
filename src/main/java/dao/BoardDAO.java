package dao;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import vo.BoardVO;

@Repository
public class BoardDAO {

	// Spring이 관리하는 객체(SqlSessionTemplate)를 자동으로 주입
	// SqlSessionTemplate : XML의 SQL을 호출하기 위해 사용하는 클래스
	@Autowired
	private SqlSessionTemplate sqlSession;
	
	// sqlSession.selectList() : MyBatis에서 미리 정의한 목록 조회 메서드
	// 여러 행 조회	selectList()
	// 한 행 조회 selectOne()
	// 등록 insert()
	// 수정 update()
	// 삭제 delete()
	// xml의 board 그룹에서 id가 selectList인 SQL 실행
	public List<BoardVO> selectList() {
		return sqlSession.selectList("board.selectList");
		
	}
	
	// 첫 번째 인자 : 실행할 SQL 쿼리 이름
	// 두 번째 인자 : SQL에 전달할 파라미터 객체
	public BoardVO selectOne(Integer id) {
		return sqlSession.selectOne("board.selectOne", id);
	}
	
	public void insert(BoardVO board) {
	    sqlSession.insert("board.insert", board);
	}
	
	public void update(BoardVO board) {
		sqlSession.update("board.update", board);
	}
	
	public void increaseLike(Integer id) {
		sqlSession.update("board.increaseLike", id);
	}
	
	public void delete(Integer id) {
		sqlSession.delete("board.delete", id);
	}
	
}

