package com.asr.contact;

public class TestMail {
    public static void main(String[] args) {
        boolean ok = MailSender.sendMail(
            "Simha Test",
            "simha@example.com",
            "Test Email",
            "This is a test email from Java!"
        );
        System.out.println("Mail send result: " + ok);
    }
}
