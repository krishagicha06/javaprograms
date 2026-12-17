class Post{
	private String username;
	private String caption;
	static int likes;
	static int commentsCount;
	
	Post(String username,String caption,int likes,int commentsCount){
		this.username=username;
		this.caption=caption;
		this.likes=likes;
		this.commentsCount=commentsCount;
	}
	Post(String username){
		this.username=username;
		this.caption="no caption";
		this.likes=0;
		this.commentsCount=0;
	}
	public void likePost(){
		likes=likes+1;
	}
	public void addComment(){
		commentsCount=commentsCount+1;
	}
	public void showPostStats(){
		System.out.println("username is :" + username);
		System.out.println("caption  is :" + caption);
		System.out.println("likes   are :" + likes);
		System.out.println("username is :" + commentsCount);
	}
	
}
class Instagram{
	public static void main(String[] args){
		Post p1 = new Post("krish","wow",2,3);
		p1.showPostStats();
		p1.likePost();
		p1.addComment();
		p1.showPostStats();
	}
}