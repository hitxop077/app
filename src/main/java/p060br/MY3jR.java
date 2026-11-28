package p060br;

import Hq.RFQ3AA8;
import java.io.IOException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p030ar.AAnYcst;
import p090cr.ECK8f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR implements p030ar.MY3jR, AAnYcst.MY3jR, Callback {
    public Call gmzPK;
    public final Request njNibPNp;
    public final AAnYcst vo5p9AUA;
    public volatile boolean zYD7SXW6;

    public MY3jR(Request request, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = request;
        this.vo5p9AUA = listener;
    }

    @Override // br.AAnYcst.MY3jR
    public void aXYSYCVY(String str, String str2, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.vo5p9AUA.onEvent(this, str, str2, data);
    }

    @Override // p030ar.MY3jR
    public void cancel() {
        this.zYD7SXW6 = true;
        Call call = this.gmzPK;
        if (call != null) {
            call.cancel();
        }
    }

    public final void eLbhX59K(Call.Factory callFactory) {
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        Call callNewCall = callFactory.newCall(this.njNibPNp);
        callNewCall.enqueue(this);
        this.gmzPK = callNewCall;
    }

    public final void ivfTYNl(Response response) {
        ECK8f eCK8fTimeout;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (!response.getIsSuccessful()) {
                this.vo5p9AUA.onFailure(this, null, response);
                CloseableKt.closeFinally(response, null);
                return;
            }
            ResponseBody responseBodyBody = response.body();
            if (!zDWsfFRp(responseBodyBody)) {
                this.vo5p9AUA.onFailure(this, new IllegalStateException("Invalid content-type: " + responseBodyBody.get$contentType()), response);
                CloseableKt.closeFinally(response, null);
                return;
            }
            Call call = this.gmzPK;
            if (call != null && (eCK8fTimeout = call.timeout()) != null) {
                eCK8fTimeout.eszJ2B0a();
            }
            Response responseEszJ2B0a = RFQ3AA8.eszJ2B0a(response);
            AAnYcst aAnYcst = new AAnYcst(responseBodyBody.get$this_asResponseBody(), this);
            try {
                if (!this.zYD7SXW6) {
                    this.vo5p9AUA.onOpen(this, responseEszJ2B0a);
                    while (!this.zYD7SXW6 && aAnYcst.zDWsfFRp()) {
                    }
                }
                if (this.zYD7SXW6) {
                    this.vo5p9AUA.onFailure(this, new IOException("canceled"), responseEszJ2B0a);
                } else {
                    this.vo5p9AUA.onClosed(this);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(response, null);
            } catch (Exception e10) {
                e = e10;
                if (this.zYD7SXW6) {
                    e = new IOException("canceled", e);
                }
                this.vo5p9AUA.onFailure(this, e, responseEszJ2B0a);
                CloseableKt.closeFinally(response, null);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(response, th2);
                throw th3;
            }
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e10, "e");
        this.vo5p9AUA.onFailure(this, e10, null);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        ivfTYNl(response);
    }

    public final boolean zDWsfFRp(ResponseBody responseBody) {
        MediaType mediaType = responseBody.get$contentType();
        return mediaType != null && Intrinsics.areEqual(mediaType.type(), "text") && Intrinsics.areEqual(mediaType.subtype(), "event-stream");
    }

    @Override // br.AAnYcst.MY3jR
    public void eszJ2B0a(long j10) {
    }
}
