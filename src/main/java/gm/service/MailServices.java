package gm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailServices {
	
	
	@Autowired
	JavaMailSender javaMailSender;

	public String sendMail(String toEmail) {
		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setFrom("praveenmittagadupula143@gmail.com");
		mail.setTo(toEmail);
		mail.setSubject("Checking Mail Sender");
		mail.setText("Congratulations");
		
		javaMailSender.send(mail);
		return "Mail Sent Successfully";
	}
}
