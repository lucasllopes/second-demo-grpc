package service;

import dev.lucaslopes.veiculo.VeiculoRequest;
import dev.lucaslopes.veiculo.VeiculoResponse;
import dev.lucaslopes.veiculo.VeiculoServiceGrpc;
import io.grpc.stub.StreamObserver;

public class VeiculoService extends VeiculoServiceGrpc.VeiculoServiceImplBase {

    @Override
    public void consultarVeiculo(VeiculoRequest request, StreamObserver<VeiculoResponse> responseObserver) {
        var response = VeiculoResponse.newBuilder()
                .setPlaca(request.getPlaca())
                .setModelo("GOL")
                .setMarca("Volks")
                .setAno(2016)
                .setDisponivel(true).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
