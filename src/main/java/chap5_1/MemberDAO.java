package chap5_1;

import org.springframework.stereotype.Component;

@Component
public class MemberDAO {
	public void select() {
		System.out.println("select 됨");
	}
}	
