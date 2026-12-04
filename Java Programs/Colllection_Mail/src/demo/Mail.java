package demo;

import java.sql.Date;
import java.time.LocalDateTime;

public class Mail implements Comparable<Mail>{
	private long mailId;
	private String form;
	private String Subject;
	private String body;
	private LocalDateTime rec_time;
	
	
	public Mail() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Mail(long mailId, String form, String subject, String body, LocalDateTime rec_time) {
		super();
		this.mailId = mailId;
		this.form = form;
		Subject = subject;
		this.body = body;
		this.rec_time = rec_time;
	}


	@Override
	public String toString() {
		return "Mail [mailId=" + mailId + ", form=" + form + ", Subject=" + Subject + ", body=" + body + ", rec_time="
				+ rec_time + "]";
	}


	@Override
	public int compareTo(Mail o) {
		int diff=0;
		diff=o.rec_time.compareTo(this.rec_time);
		
		return diff;
	}


	
	

}
