package chap8;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	private static AnnotationConfigApplicationContext ctx = null;
	
	public static void main(String[] args) {
		ctx = new AnnotationConfigApplicationContext(AppCtx.class);

		MemberDao memberdao = ctx.getBean(MemberDao.class);
//		Member member = new Member("soliger@tf2.com", "1111", "soliger", null);
//		
//		memberdao.insert(member);
//		System.out.println("성공");
		
		Member member = memberdao.selectByEmail1("scout@tf2.com");
		System.out.println(member);
	}

}
