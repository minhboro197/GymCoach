package org.example.Grpc;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import user.*;

@Service
public class UserClientService {
    @GrpcClient("user-service")
    private UserServiceGrpc.UserServiceBlockingStub userserviceBlockingStub;

    public CheckUserGrpc checkUser(String email){
        UserIdRequestGrpc userIdRequestGrpc = UserIdRequestGrpc.newBuilder().setEmail(email).build();
        return userserviceBlockingStub.getUserOrCreateNew(userIdRequestGrpc);
    }

    public UserEmailPassWordResponseGrpc checkLogin(String email, String password){
        UserEmailPassWordRequestGrpc userEmailPassWordRequestGrpc = UserEmailPassWordRequestGrpc.newBuilder()
                .setEmail(email)
                .setPassword(password).build();
        return userserviceBlockingStub.checkLogin(userEmailPassWordRequestGrpc);
    }
}