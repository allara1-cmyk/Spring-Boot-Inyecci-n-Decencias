package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("smsService")
public class SMS_Service implements MessageService {

    @Override
    public String enviarMensaje(String destinatario, String mensaje) {
        return "Enviando SMS a " + destinatario + " : " + mensaje;
    }
}
