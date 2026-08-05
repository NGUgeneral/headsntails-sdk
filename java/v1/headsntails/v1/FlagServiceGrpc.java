package headsntails.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: flag.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FlagServiceGrpc {

  private FlagServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "headsntails.v1.FlagService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<headsntails.v1.Flag.GetFlagRequest,
      headsntails.v1.Flag.GetFlagResponse> getGetFlagMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFlag",
      requestType = headsntails.v1.Flag.GetFlagRequest.class,
      responseType = headsntails.v1.Flag.GetFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<headsntails.v1.Flag.GetFlagRequest,
      headsntails.v1.Flag.GetFlagResponse> getGetFlagMethod() {
    io.grpc.MethodDescriptor<headsntails.v1.Flag.GetFlagRequest, headsntails.v1.Flag.GetFlagResponse> getGetFlagMethod;
    if ((getGetFlagMethod = FlagServiceGrpc.getGetFlagMethod) == null) {
      synchronized (FlagServiceGrpc.class) {
        if ((getGetFlagMethod = FlagServiceGrpc.getGetFlagMethod) == null) {
          FlagServiceGrpc.getGetFlagMethod = getGetFlagMethod =
              io.grpc.MethodDescriptor.<headsntails.v1.Flag.GetFlagRequest, headsntails.v1.Flag.GetFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFlag"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  headsntails.v1.Flag.GetFlagRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  headsntails.v1.Flag.GetFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FlagServiceMethodDescriptorSupplier("GetFlag"))
              .build();
        }
      }
    }
    return getGetFlagMethod;
  }

  private static volatile io.grpc.MethodDescriptor<headsntails.v1.Flag.GetAllFlagsRequest,
      headsntails.v1.Flag.GetAllFlagsResponse> getGetAllFlagsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAllFlags",
      requestType = headsntails.v1.Flag.GetAllFlagsRequest.class,
      responseType = headsntails.v1.Flag.GetAllFlagsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<headsntails.v1.Flag.GetAllFlagsRequest,
      headsntails.v1.Flag.GetAllFlagsResponse> getGetAllFlagsMethod() {
    io.grpc.MethodDescriptor<headsntails.v1.Flag.GetAllFlagsRequest, headsntails.v1.Flag.GetAllFlagsResponse> getGetAllFlagsMethod;
    if ((getGetAllFlagsMethod = FlagServiceGrpc.getGetAllFlagsMethod) == null) {
      synchronized (FlagServiceGrpc.class) {
        if ((getGetAllFlagsMethod = FlagServiceGrpc.getGetAllFlagsMethod) == null) {
          FlagServiceGrpc.getGetAllFlagsMethod = getGetAllFlagsMethod =
              io.grpc.MethodDescriptor.<headsntails.v1.Flag.GetAllFlagsRequest, headsntails.v1.Flag.GetAllFlagsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllFlags"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  headsntails.v1.Flag.GetAllFlagsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  headsntails.v1.Flag.GetAllFlagsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FlagServiceMethodDescriptorSupplier("GetAllFlags"))
              .build();
        }
      }
    }
    return getGetAllFlagsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FlagServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FlagServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FlagServiceStub>() {
        @java.lang.Override
        public FlagServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FlagServiceStub(channel, callOptions);
        }
      };
    return FlagServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FlagServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FlagServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FlagServiceBlockingStub>() {
        @java.lang.Override
        public FlagServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FlagServiceBlockingStub(channel, callOptions);
        }
      };
    return FlagServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FlagServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FlagServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FlagServiceFutureStub>() {
        @java.lang.Override
        public FlagServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FlagServiceFutureStub(channel, callOptions);
        }
      };
    return FlagServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void getFlag(headsntails.v1.Flag.GetFlagRequest request,
        io.grpc.stub.StreamObserver<headsntails.v1.Flag.GetFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFlagMethod(), responseObserver);
    }

    /**
     */
    default void getAllFlags(headsntails.v1.Flag.GetAllFlagsRequest request,
        io.grpc.stub.StreamObserver<headsntails.v1.Flag.GetAllFlagsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllFlagsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service FlagService.
   */
  public static abstract class FlagServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return FlagServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service FlagService.
   */
  public static final class FlagServiceStub
      extends io.grpc.stub.AbstractAsyncStub<FlagServiceStub> {
    private FlagServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FlagServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FlagServiceStub(channel, callOptions);
    }

    /**
     */
    public void getFlag(headsntails.v1.Flag.GetFlagRequest request,
        io.grpc.stub.StreamObserver<headsntails.v1.Flag.GetFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFlagMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAllFlags(headsntails.v1.Flag.GetAllFlagsRequest request,
        io.grpc.stub.StreamObserver<headsntails.v1.Flag.GetAllFlagsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAllFlagsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service FlagService.
   */
  public static final class FlagServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<FlagServiceBlockingStub> {
    private FlagServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FlagServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FlagServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public headsntails.v1.Flag.GetFlagResponse getFlag(headsntails.v1.Flag.GetFlagRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFlagMethod(), getCallOptions(), request);
    }

    /**
     */
    public headsntails.v1.Flag.GetAllFlagsResponse getAllFlags(headsntails.v1.Flag.GetAllFlagsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAllFlagsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service FlagService.
   */
  public static final class FlagServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<FlagServiceFutureStub> {
    private FlagServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FlagServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FlagServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<headsntails.v1.Flag.GetFlagResponse> getFlag(
        headsntails.v1.Flag.GetFlagRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFlagMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<headsntails.v1.Flag.GetAllFlagsResponse> getAllFlags(
        headsntails.v1.Flag.GetAllFlagsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAllFlagsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_FLAG = 0;
  private static final int METHODID_GET_ALL_FLAGS = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_FLAG:
          serviceImpl.getFlag((headsntails.v1.Flag.GetFlagRequest) request,
              (io.grpc.stub.StreamObserver<headsntails.v1.Flag.GetFlagResponse>) responseObserver);
          break;
        case METHODID_GET_ALL_FLAGS:
          serviceImpl.getAllFlags((headsntails.v1.Flag.GetAllFlagsRequest) request,
              (io.grpc.stub.StreamObserver<headsntails.v1.Flag.GetAllFlagsResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetFlagMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              headsntails.v1.Flag.GetFlagRequest,
              headsntails.v1.Flag.GetFlagResponse>(
                service, METHODID_GET_FLAG)))
        .addMethod(
          getGetAllFlagsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              headsntails.v1.Flag.GetAllFlagsRequest,
              headsntails.v1.Flag.GetAllFlagsResponse>(
                service, METHODID_GET_ALL_FLAGS)))
        .build();
  }

  private static abstract class FlagServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FlagServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return headsntails.v1.Flag.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FlagService");
    }
  }

  private static final class FlagServiceFileDescriptorSupplier
      extends FlagServiceBaseDescriptorSupplier {
    FlagServiceFileDescriptorSupplier() {}
  }

  private static final class FlagServiceMethodDescriptorSupplier
      extends FlagServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    FlagServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (FlagServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FlagServiceFileDescriptorSupplier())
              .addMethod(getGetFlagMethod())
              .addMethod(getGetAllFlagsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
