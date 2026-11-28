package net.one97.storefront.network;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Resource<T> {
    private T data;
    private Throwable error;
    private RequestType requestType;
    private Status status;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Builder<T> {
        private T data;
        private Throwable error;
        private RequestType requestType;
        private Status status;

        public Builder<T> body(T t10) {
            this.data = t10;
            return this;
        }

        public Resource<T> build() {
            return new Resource<>(this);
        }

        public Builder<T> error(Throwable th2) {
            this.error = th2;
            return this;
        }

        public Builder<T> requestType(RequestType requestType) {
            this.requestType = requestType;
            return this;
        }

        public Builder<T> status(Status status) {
            this.status = status;
            return this;
        }
    }

    public static <T> Resource error(Throwable th2) {
        return new Builder().error(th2).status(Status.FAIL).build();
    }

    public static <T> Resource progress(RequestType requestType) {
        return new Builder().requestType(requestType).status(Status.PROGRESS).build();
    }

    public static <T> Resource success(T t10) {
        return new Builder().body(t10).status(Status.SUCCESS).build();
    }

    public T getData() {
        return this.data;
    }

    public Throwable getError() {
        return this.error;
    }

    public RequestType getRequestType() {
        return this.requestType;
    }

    public Status getStatus() {
        return this.status;
    }

    public Resource<T> setRequestType(RequestType requestType) {
        this.requestType = requestType;
        return this;
    }

    private Resource() {
    }

    private Resource(Builder<T> builder) {
        this.data = (T) ((Builder) builder).data;
        this.error = ((Builder) builder).error;
        this.status = ((Builder) builder).status;
        this.requestType = ((Builder) builder).requestType;
    }
}
