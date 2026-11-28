package coil.network;

import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends RuntimeException {
    private final Response response;

    public LNd998w(Response response) {
        super("HTTP " + response.code() + ": " + response.message());
        this.response = response;
    }

    public final Response getResponse() {
        return this.response;
    }
}
