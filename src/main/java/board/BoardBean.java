package board;

//Bean : 게시글 데이터 저장 및 전달
public class BoardBean { 
	
	private int id;
	
	private String title;
	
	private String content;
	
	private int likeCount;
	
	//Getter, Setter 단축키 : ALT + Shift + S → R
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id =id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getContent() {
		return content;
	}
	
	public void setContent(String content) {
		this.content = content;
	}
	
	public int getLikeCount() {
		return likeCount;
	}
	
	public void setLikeCount(int likeCount) {
		this.likeCount = likeCount;
	}
	
}
