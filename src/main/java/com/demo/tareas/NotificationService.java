package com.demo.tareas;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationService {
    private final MessageService emailService;
    private final MessageService smsService;
    private final MessageService socialMediaService;
    private final ReporteInterface reporteInterface;

    public NotificationService(
        @Qualifier("emailService") MessageService emailService,
        @Qualifier("smsService") MessageService smsService,
        @Qualifier("socialMediaService") MessageService socialMediaService,
        @Qualifier("reporteService") ReporteInterface reporteInterface
    ){
        this.emailService = emailService;
        this.smsService = smsService;
        this.socialMediaService = socialMediaService;
        this.reporteInterface = reporteInterface;
    }

    public String enviarReportePdf(String mensaje) {
        return reporteInterface.enviarReporte(mensaje);
    }

    public String notificarUsuarioCorreo(String usuario, String mensaje) {
        return emailService.enviarMensaje(usuario, mensaje);
    }

    public String notificarUsuarioSMS(String numero, String mensaje) {
        return smsService.enviarMensaje(numero, mensaje);
    }

    public String notificarUsuarioSocialMedia(String usuario, String mensaje) {
        return socialMediaService.enviarMensaje(usuario, mensaje);
    }

}
