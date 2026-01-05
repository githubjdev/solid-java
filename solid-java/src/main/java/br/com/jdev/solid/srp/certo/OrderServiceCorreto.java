package br.com.jdev.solid.srp.certo;

public class OrderServiceCorreto {

    private final OrderRepository repository;
    private final EmailService emailService;
    private final Logger logger;

    public OrderServiceCorreto(OrderRepository repository, EmailService emailService, Logger logger) {
        this.repository = repository;
        this.emailService = emailService;
        this.logger = logger;
    }

    public void processar(String email) {
        repository.salvarPedido();
        emailService.enviarEmailConfirmacao(email);
        logger.log("Pedido finalizado para " + email);
    }
}