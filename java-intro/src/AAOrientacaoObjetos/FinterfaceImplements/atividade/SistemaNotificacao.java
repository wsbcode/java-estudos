package AAOrientacaoObjetos.FinterfaceImplements.atividade;


// INTERFACE: contrato de notificação
interface NotificavelExemplo {
    void enviarNotificacao(String mensagem);
}

// CLASSE 1: implementa notificação por e-mail
class NotificacaoEmailExemplo implements NotificavelExemplo {

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("E-mail enviado: " + mensagem);
    }
}

// CLASSE 2: implementa notificação por SMS
class NotificacaoSmsExemplo implements NotificavelExemplo {

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}

public class SistemaNotificacao {

    // MÉTODO POLIMÓRFICO: aceita qualquer classe que implemente NotificavelExemplo
    static void dispararNotificacao(NotificavelExemplo notificavel, String mensagem) {
        notificavel.enviarNotificacao(mensagem);
    }

    public static void main(String[] args) {

        // UPCASTING: objetos passados como NotificavelExemplo
        NotificavelExemplo notificacaoEmail = new NotificacaoEmailExemplo();
        NotificavelExemplo notificacaoSms = new NotificacaoSmsExemplo();

        // POLIMORFISMO: cada um executa sua própria versão do método
        dispararNotificacao(notificacaoEmail, "Bem-vindo!");
        dispararNotificacao(notificacaoSms, "Código: 1234");
    }
}