package p030ar;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import p060br.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static final MY3jR.InterfaceC0746MY3jR aXYSYCVY(final Call.Factory callFactory) {
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        return new MY3jR.InterfaceC0746MY3jR() { // from class: ar.RFQ3AA8
            @Override // p030ar.MY3jR.InterfaceC0746MY3jR
            public final MY3jR eszJ2B0a(Request request, AAnYcst aAnYcst) {
                return LNd998w.zDWsfFRp(callFactory, request, aAnYcst);
            }
        };
    }

    public static final /* synthetic */ MY3jR.InterfaceC0746MY3jR eLbhX59K(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return aXYSYCVY(client);
    }

    public static final MY3jR zDWsfFRp(Call.Factory factory, Request request, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (request.header("Accept") == null) {
            request = request.newBuilder().addHeader("Accept", "text/event-stream").build();
        }
        MY3jR mY3jR = new MY3jR(request, listener);
        mY3jR.eLbhX59K(factory);
        return mY3jR;
    }
}
