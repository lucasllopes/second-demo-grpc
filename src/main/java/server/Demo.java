package server;

import service.VeiculoService;

public class Demo {

    public static void main(String[] args) throws InterruptedException {
        GrpcServer.create(6565,
                        builder -> {
                            builder.addService(new VeiculoService());
                        })
                .start().await();
    }
}
