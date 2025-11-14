package com.asr.contact;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class MailSender {

    private static final String FROM_EMAIL = "amarasimha2001@gmail.com";
    private static final String APP_PASSWORD = "prmsqtsxztkkulnb"; // your Gmail app password

    public static boolean sendMail(String name, String userEmail, String subject, String messageText) {
        boolean sent = false;

        try {
            // Gmail SMTP configuration
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            // Gmail authentication
            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
                }
            });

            // Build the message
            String body = String.format("""
                📬 New Message Received!

                👤 Name: %s
                📧 Email: %s
                📝 Subject: %s

                💬 Message:
                %s
                """, name, userEmail, subject, messageText);

            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(FROM_EMAIL));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(FROM_EMAIL));
            msg.setSubject("New Contact: " + subject);
            msg.setHeader("Content-Type", "text/plain; charset=UTF-8");

            // ✅ FIXED LINE
            msg.setText(body); // use single argument

            Transport.send(msg);
            System.out.println("[MailSender] ✅ Email sent successfully!");
            sent = true;

        } catch (MessagingException e) {
            System.err.println("[MailSender] ❌ Email send failed:");
            e.printStackTrace();
        }

        return sent;
    }
}
