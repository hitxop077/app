package Hq;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static final Response eszJ2B0a(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return response.newBuilder().body(new AAnYcst(response.body().get$contentType(), response.body().get$contentLength())).build();
    }
}
