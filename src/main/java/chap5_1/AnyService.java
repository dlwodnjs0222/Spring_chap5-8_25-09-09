package chap5_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AnyService {
	
	@Autowired
	private MemberDAO memberDao;
	
	public void listALL() {
		memberDao.select();
	}
	
	
}
