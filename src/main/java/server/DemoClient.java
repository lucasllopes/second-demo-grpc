package server;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import dev.lucaslopes.veiculo.VeiculoServiceGrpc;
import dev.lucaslopes.veiculo.VeiculoRequest;
import dev.lucaslopes.veiculo.VeiculoResponse;

import java.util.logging.Logger;

public class DemoClient {

    private static Logger logger = Logger.getLogger(DemoClient.class.getName());

    public static void main(String[] args) {
        // representa o canal de comunicacao
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 6565).usePlaintext().build();

        // utiliza o metodo de maneira unary
        // stub representa o metodo a ser utilizado
        VeiculoServiceGrpc.VeiculoServiceBlockingStub stub =
                VeiculoServiceGrpc.newBlockingStub(channel);

        VeiculoRequest request = VeiculoRequest.newBuilder().setPlaca("AAA-1234").build();

        VeiculoResponse response = stub.consultarVeiculo(request);

        logger.info(response.toString());

        channel.shutdownNow();

    }
}
