package chap8;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

@Component
public class MemberDao {
	private JdbcTemplate jdbcTemplate;
	
	public MemberDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	public void insert(Member member) {
		jdbcTemplate.update(
			"insert into member (email, name, password) values (?, ?, ?)",
			member.getEmail(), member.getName(), member.getPassword()
		);
	}
	
	public Member selectByEmail1(String email) {
		return jdbcTemplate.queryForObject("select * from member where email = ?", 
				new BeanPropertyRowMapper<>(Member.class), email);
	}
	
	
	public Member selectByEmail2(String email) {
		List<Member> results = jdbcTemplate.query("select * from member where email = ?", 
				new RowMapper<Member>() {

			@Override
			public Member mapRow(ResultSet rs, int rowNum) throws SQLException {
				Member member = new Member(null, rs.getString("email"), 
						rs.getString("password"), rs.getString("name"), null);
				return member;
			}
			
		}, email);
			
		return results.isEmpty() ? null : results.get(0);
	}
	
}
