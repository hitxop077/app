package Jq;

import Hq.Lx1jI;
import Lq.SFMiYa;
import Mq.HicDZW;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import p090cr.ECK8f;
import p090cr.Kuh1mAB7;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements Interceptor {
    public static final C0099MY3jR aXYSYCVY = new C0099MY3jR(null);
    public final Cache eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class AAnYcst implements Kuh1mAB7 {
        public final /* synthetic */ RFQ3AA8 gmzPK;
        public boolean njNibPNp;
        public final /* synthetic */ p090cr.W7Cnq5 vo5p9AUA;
        public final /* synthetic */ p090cr.XbU7b zYD7SXW6;

        public AAnYcst(p090cr.W7Cnq5 w7Cnq5, RFQ3AA8 rfq3aa8, p090cr.XbU7b xbU7b) {
            this.vo5p9AUA = w7Cnq5;
            this.gmzPK = rfq3aa8;
            this.zYD7SXW6 = xbU7b;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            if (!this.njNibPNp && !Lx1jI.zPJpxWz(this, 100, TimeUnit.MILLISECONDS)) {
                this.njNibPNp = true;
                this.gmzPK.abort();
            }
            this.vo5p9AUA.close();
        }

        @Override // p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                long j11 = this.vo5p9AUA.read(sink, j10);
                if (j11 != -1) {
                    sink.rjljd6i(this.zYD7SXW6.zDWsfFRp(), sink.size() - j11, j11);
                    this.zYD7SXW6.wsnPLH();
                    return j11;
                }
                if (!this.njNibPNp) {
                    this.njNibPNp = true;
                    this.zYD7SXW6.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.njNibPNp) {
                    throw e10;
                }
                this.njNibPNp = true;
                this.gmzPK.abort();
                throw e10;
            }
        }

        @Override // p090cr.Kuh1mAB7
        /* JADX INFO: renamed from: timeout */
        public ECK8f getTimeout() {
            return this.vo5p9AUA.getTimeout();
        }
    }

    /* JADX INFO: renamed from: Jq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0099MY3jR {
        public /* synthetic */ C0099MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Headers aXYSYCVY(Headers headers, Headers headers2) {
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                String strValue = headers.value(i10);
                if ((!StringsKt.equals(ThreatDetectionStatus.VULN_ACTION_WARNING, strName, true) || !StringsKt.startsWith$default(strValue, "1", false, 2, (Object) null)) && (eLbhX59K(strName) || !zDWsfFRp(strName) || headers2.get(strName) == null)) {
                    builder.addLenient$okhttp(strName, strValue);
                }
            }
            int size2 = headers2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strName2 = headers2.name(i11);
                if (!eLbhX59K(strName2) && zDWsfFRp(strName2)) {
                    builder.addLenient$okhttp(strName2, headers2.value(i11));
                }
            }
            return builder.build();
        }

        public final boolean eLbhX59K(String str) {
            return StringsKt.equals("Content-Length", str, true) || StringsKt.equals("Content-Encoding", str, true) || StringsKt.equals("Content-Type", str, true);
        }

        public final boolean zDWsfFRp(String str) {
            return (StringsKt.equals("Connection", str, true) || StringsKt.equals("Keep-Alive", str, true) || StringsKt.equals("Proxy-Authenticate", str, true) || StringsKt.equals("Proxy-Authorization", str, true) || StringsKt.equals("TE", str, true) || StringsKt.equals("Trailers", str, true) || StringsKt.equals("Transfer-Encoding", str, true) || StringsKt.equals("Upgrade", str, true)) ? false : true;
        }

        public C0099MY3jR() {
        }
    }

    public MY3jR(Cache cache) {
        this.eszJ2B0a = cache;
    }

    public final Response eszJ2B0a(RFQ3AA8 rfq3aa8, Response response) {
        if (rfq3aa8 == null) {
            return response;
        }
        AAnYcst aAnYcst = new AAnYcst(response.body().getBodySource(), rfq3aa8, ZKBAd.aXYSYCVY(rfq3aa8.getBody()));
        return response.newBuilder().body(new HicDZW(Response.header$default(response, "Content-Type", null, 2, null), response.body().get$contentLength(), ZKBAd.eLbhX59K(aAnYcst))).build();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        EventListener eventListenerUTIfLNK0;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Call call = chain.call();
        Cache cache = this.eszJ2B0a;
        Response response = cache != null ? cache.get$okhttp(Jq.AAnYcst.aXYSYCVY(chain.request())) : null;
        LNd998w lNd998wAXYSYCVY = new LNd998w.AAnYcst(System.currentTimeMillis(), chain.request(), response).aXYSYCVY();
        Request requestAXYSYCVY = lNd998wAXYSYCVY.aXYSYCVY();
        Response responseEszJ2B0a = lNd998wAXYSYCVY.eszJ2B0a();
        Cache cache2 = this.eszJ2B0a;
        if (cache2 != null) {
            cache2.trackResponse$okhttp(lNd998wAXYSYCVY);
        }
        SFMiYa sFMiYa = call instanceof SFMiYa ? (SFMiYa) call : null;
        if (sFMiYa == null || (eventListenerUTIfLNK0 = sFMiYa.uTIfLNK0()) == null) {
            eventListenerUTIfLNK0 = EventListener.NONE;
        }
        if (response != null && responseEszJ2B0a == null) {
            Hq.GU39Hcg.osx7Pl0E(response.body());
        }
        if (requestAXYSYCVY == null && responseEszJ2B0a == null) {
            Response responseBuild = new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").sentRequestAtMillis(-1L).receivedResponseAtMillis(System.currentTimeMillis()).build();
            eventListenerUTIfLNK0.satisfactionFailure(call, responseBuild);
            return responseBuild;
        }
        if (requestAXYSYCVY == null) {
            Intrinsics.checkNotNull(responseEszJ2B0a);
            Response responseBuild2 = responseEszJ2B0a.newBuilder().cacheResponse(Hq.RFQ3AA8.eszJ2B0a(responseEszJ2B0a)).build();
            eventListenerUTIfLNK0.cacheHit(call, responseBuild2);
            return responseBuild2;
        }
        if (responseEszJ2B0a != null) {
            eventListenerUTIfLNK0.cacheConditionalHit(call, responseEszJ2B0a);
        } else if (this.eszJ2B0a != null) {
            eventListenerUTIfLNK0.cacheMiss(call);
        }
        try {
            Response responseProceed = chain.proceed(requestAXYSYCVY);
            if (responseProceed == null && response != null) {
                Hq.GU39Hcg.osx7Pl0E(response.body());
            }
            if (responseEszJ2B0a != null) {
                if (responseProceed != null && responseProceed.code() == 304) {
                    Response responseBuild3 = responseEszJ2B0a.newBuilder().headers(aXYSYCVY.aXYSYCVY(responseEszJ2B0a.headers(), responseProceed.headers())).sentRequestAtMillis(responseProceed.sentRequestAtMillis()).receivedResponseAtMillis(responseProceed.receivedResponseAtMillis()).cacheResponse(Hq.RFQ3AA8.eszJ2B0a(responseEszJ2B0a)).networkResponse(Hq.RFQ3AA8.eszJ2B0a(responseProceed)).build();
                    responseProceed.body().close();
                    Cache cache3 = this.eszJ2B0a;
                    Intrinsics.checkNotNull(cache3);
                    cache3.trackConditionalCacheHit$okhttp();
                    this.eszJ2B0a.update$okhttp(responseEszJ2B0a, responseBuild3);
                    eventListenerUTIfLNK0.cacheHit(call, responseBuild3);
                    return responseBuild3;
                }
                Hq.GU39Hcg.osx7Pl0E(responseEszJ2B0a.body());
            }
            Intrinsics.checkNotNull(responseProceed);
            Response responseBuild4 = responseProceed.newBuilder().cacheResponse(responseEszJ2B0a != null ? Hq.RFQ3AA8.eszJ2B0a(responseEszJ2B0a) : null).networkResponse(Hq.RFQ3AA8.eszJ2B0a(responseProceed)).build();
            if (this.eszJ2B0a != null) {
                Request requestAXYSYCVY2 = Jq.AAnYcst.aXYSYCVY(requestAXYSYCVY);
                if (Mq.XbU7b.aXYSYCVY(responseBuild4) && LNd998w.eLbhX59K.eszJ2B0a(responseBuild4, requestAXYSYCVY2)) {
                    Response responseEszJ2B0a2 = eszJ2B0a(this.eszJ2B0a.put$okhttp(responseBuild4.newBuilder().request(requestAXYSYCVY2).build()), responseBuild4);
                    if (responseEszJ2B0a != null) {
                        eventListenerUTIfLNK0.cacheMiss(call);
                    }
                    return responseEszJ2B0a2;
                }
                if (Mq.W7Cnq5.eszJ2B0a(requestAXYSYCVY.method())) {
                    try {
                        this.eszJ2B0a.remove$okhttp(requestAXYSYCVY);
                    } catch (IOException unused) {
                    }
                }
            }
            return responseBuild4;
        } catch (Throwable th2) {
            if (response != null) {
                Hq.GU39Hcg.osx7Pl0E(response.body());
            }
            throw th2;
        }
    }
}
