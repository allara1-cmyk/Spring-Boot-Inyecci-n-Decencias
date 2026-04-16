package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("emailService")
public class EmailService implements MessageService{

    @Override
    public String enviarMensaje(String destinatario, String mensaje) {
        return "Enviando correo a " + destinatario + " : " + mensaje;
    }
}
