package org.example.GRPC;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import user.UserIdRequestGrpc;
import user.UserIdResponseGrpc;
import user.UserServiceGrpc;


@Service
public class UserClientService {
    @GrpcClient("user-service")
    private UserServiceGrpc.UserServiceBlockingStub userserviceBlockingStub;
    public Integer getUserId(String email){
        UserIdRequestGrpc userIdRequestGrpc = UserIdRequestGrpc.newBuilder().setEmail(email).build();
        UserIdResponseGrpc userIdResponseGrpc = userserviceBlockingStub.getUser(userIdRequestGrpc);
        return Integer.valueOf(userIdResponseGrpc.getId());
    }
}
