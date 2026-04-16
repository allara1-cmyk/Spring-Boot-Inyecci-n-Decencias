package com.demo.tareas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/")
    public String enviarNotificaciones() {

        String resultado1 = notificationService.notificarUsuarioCorreo(
                "juan@email.com",
                "Tu pedido fue confirmado."
        );

        String resultado2 = notificationService.notificarUsuarioSMS(
                "+593987654321",
                "Tu código es 1234."
        );

        String resultado3 = notificationService.notificarUsuarioSocialMedia(
                "@juan123",
                "¡Tienes una nueva oferta!"
        );

        String reporte = notificationService.enviarReportePdf(
                "Reporte enviar"
        );

        return "<p>" + reporte + "</p>"
                + "<p>" + resultado1 + "</p>"
                + "<p>" + resultado2 + "</p>"
                + "<p>" + resultado3 + "</p>";
    }
}

