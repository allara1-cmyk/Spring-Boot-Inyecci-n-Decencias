package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("socialMediaService")
public class SocialMediaService implements MessageService {

    @Override
    public String enviarMensaje(String destinatario, String mensaje) {
        return "Enviando mensaje por Facebook a " + destinatario + " : " + mensaje;
    }
}
