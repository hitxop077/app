package retrofit2;

import java.util.Objects;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class ZKBAd<T> {
    public final Object aXYSYCVY;
    public final ResponseBody eLbhX59K;
    public final Response eszJ2B0a;

    public ZKBAd(Response response, Object obj, ResponseBody responseBody) {
        this.eszJ2B0a = response;
        this.aXYSYCVY = obj;
        this.eLbhX59K = responseBody;
    }

    public static ZKBAd eLbhX59K(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.getIsSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new ZKBAd(response, null, responseBody);
    }

    public static ZKBAd osx7Pl0E(Object obj, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.getIsSuccessful()) {
            return new ZKBAd(response, obj, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a.code();
    }

    public Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String ivfTYNl() {
        return this.eszJ2B0a.message();
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }

    public boolean zDWsfFRp() {
        return this.eszJ2B0a.getIsSuccessful();
    }
}
