package com.payroll.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.util.Properties;

public class EmailService {

    // Mailtrap SMTP credentials
    private static final String SMTP_HOST = "sandbox.smtp.mailtrap.io";
    private static final String SMTP_PORT = "587";

    private static final String SMTP_USERNAME = "66afd16bf854a3";   // replace with your username
    private static final String SMTP_PASSWORD = "7cb88c56de5c11"; // replace

    private static final String FROM_EMAIL = "no-reply@payroll.com";

    public static void sendCredentials(String toEmail, String username, String password) {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(SMTP_USERNAME, SMTP_PASSWORD);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );

            message.setSubject("Employee Portal Login Credentials");

            message.setText(
                    "Hello,\n\n" +
                            "Your Employee Portal account has been created.\n\n" +
                            "Username: " + username + "\n" +
                            "Password: " + password + "\n\n" +
                            "Regards,\nPayroll Team"
            );

            Transport.send(message);

            System.out.println("Email sent successfully (Mailtrap)");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
