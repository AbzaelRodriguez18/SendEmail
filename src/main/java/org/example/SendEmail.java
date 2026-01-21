package org.example;

import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.util.Properties;
import java.io.File; // Importación necesaria para verificar el archivo

public class SendEmail {

    public void mandarCorreo() {
        // El correo gmail de envío
        String correoEnvia = "rodriguezabzael2@gmail.com";

        String claveCorreo = "";

        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
        properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.user", correoEnvia);
        properties.put("mail.password", claveCorreo);

        Session session = Session.getInstance(properties, null);

        try {
            MimeMessage mimeMessage = new MimeMessage(session);
            mimeMessage.setFrom(new InternetAddress(correoEnvia));

            InternetAddress[] internetAddresses = {
                    new InternetAddress("rodriguezabzael2@gmail.com") // Puedes cambiar el destinatario aquí
            };
            mimeMessage.setRecipients(Message.RecipientType.TO, internetAddresses);
            mimeMessage.setSubject("¡Bienvenido a nuestra App! 🚀");

            //El texto en html
            MimeBodyPart htmlPart = new MimeBodyPart();
            String htmlContent = "<h1>¡Bienvenido, Cliente!</h1>"
                    + "<p>Estamos encantados de que te hayas registrado en nuestra aplicación.</p>"
                    + "<p>Esperamos que disfrutes de nuestros servicios.</p>"
                    + "<br><p><i>Atentamente, el equipo de desarrollo.</i></p>";

            // Especificamos que el contenido es text/html y la codificación utf-8
            htmlPart.setContent(htmlContent, "text/html; charset=utf-8");

            MimeBodyPart imagePart = new MimeBodyPart();

            // Usamos este formato para que Java busque directamente la ruta del archivo del usuario que este probando el codigo
            String rutaImagen = System.getProperty("user.home") + "/Desktop/puesta-de-sol-en-edificios-de-oficinas-en-austin-texas.webp";

            File file = new File(rutaImagen);
            if(file.exists()) {
                imagePart.attachFile(file);
            } else {
                System.out.println("ADVERTENCIA: No se encontró la imagen en la ruta: " + rutaImagen);
                // Si no existe, al menos enviamos un texto alternativo en esa parte
                imagePart.setText("Imagen no encontrada.");
            }

            // 5. JUNTAR AMBAS PARTES EN EL MULTIPART
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(htmlPart);  // Añadimos el HTML
            multipart.addBodyPart(imagePart); // Añadimos la imagen

            // Asignamos el multipart al cuerpo del mensaje final
            mimeMessage.setContent(multipart);

            Transport transport = session.getTransport("smtp");
            transport.connect(correoEnvia, claveCorreo);
            transport.sendMessage(mimeMessage, mimeMessage.getAllRecipients());
            transport.close();

            System.out.println("Correo enviado exitosamente a " + internetAddresses[0]);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SendEmail correoTexto = new SendEmail();
        correoTexto.mandarCorreo();
    }
}