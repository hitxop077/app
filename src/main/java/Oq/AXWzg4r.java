package Oq;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import p090cr.ECK8f;
import p090cr.FsJiNjAN;
import p090cr.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r implements Mq.LNd998w {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final List oZ7qYn = Hq.Lx1jI.uTIfLNK0("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List rjljd6i = Hq.Lx1jI.uTIfLNK0("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final Mq.GU39Hcg aXYSYCVY;
    public final U080F eLbhX59K;
    public final Mq.LNd998w.MY3jR eszJ2B0a;
    public final Protocol ivfTYNl;
    public volatile boolean osx7Pl0E;
    public volatile Jg4Z0Io9 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Response.Builder aXYSYCVY(Headers headerBlock, Protocol protocol) throws ProtocolException {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            Headers.Builder builder = new Headers.Builder();
            int size = headerBlock.size();
            Mq.Bv3FS bv3FSEszJ2B0a = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headerBlock.name(i10);
                String strValue = headerBlock.value(i10);
                if (Intrinsics.areEqual(strName, ":status")) {
                    bv3FSEszJ2B0a = Mq.Bv3FS.zDWsfFRp.eszJ2B0a("HTTP/1.1 " + strValue);
                } else if (!AXWzg4r.rjljd6i.contains(strName)) {
                    builder.addLenient$okhttp(strName, strValue);
                }
            }
            if (bv3FSEszJ2B0a != null) {
                return new Response.Builder().protocol(protocol).code(bv3FSEszJ2B0a.aXYSYCVY).message(bv3FSEszJ2B0a.eLbhX59K).headers(builder.build());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public final List eszJ2B0a(Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Headers headers = request.headers();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new LNd998w(LNd998w.dUI84, request.method()));
            arrayList.add(new LNd998w(LNd998w.oZ7qYn, Mq.JQAVH.eszJ2B0a.eLbhX59K(request.url())));
            String strHeader = request.header("Host");
            if (strHeader != null) {
                arrayList.add(new LNd998w(LNd998w.zPJpxWz, strHeader));
            }
            arrayList.add(new LNd998w(LNd998w.rjljd6i, request.url().scheme()));
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase = strName.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!AXWzg4r.oZ7qYn.contains(lowerCase) || (Intrinsics.areEqual(lowerCase, "te") && Intrinsics.areEqual(headers.value(i10), "trailers"))) {
                    arrayList.add(new LNd998w(lowerCase, headers.value(i10)));
                }
            }
            return arrayList;
        }

        public MY3jR() {
        }
    }

    public AXWzg4r(OkHttpClient client, Mq.LNd998w.MY3jR carrier, Mq.GU39Hcg chain, U080F http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.eszJ2B0a = carrier;
        this.aXYSYCVY = chain;
        this.eLbhX59K = http2Connection;
        List<Protocol> listProtocols = client.protocols();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.ivfTYNl = listProtocols.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // Mq.LNd998w
    public FsJiNjAN aXYSYCVY(Request request, long j10) {
        Intrinsics.checkNotNullParameter(request, "request");
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        Intrinsics.checkNotNull(jg4Z0Io9);
        return jg4Z0Io9.yxejkub();
    }

    @Override // Mq.LNd998w
    public void cancel() {
        this.osx7Pl0E = true;
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        if (jg4Z0Io9 != null) {
            jg4Z0Io9.dUI84(AAnYcst.CANCEL);
        }
    }

    @Override // Mq.LNd998w
    public boolean dUI84() {
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        return jg4Z0Io9 != null && jg4Z0Io9.bsO5Vo();
    }

    @Override // Mq.LNd998w
    public void eLbhX59K() {
        this.eLbhX59K.flush();
    }

    @Override // Mq.LNd998w
    public Kuh1mAB7 eszJ2B0a(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        Intrinsics.checkNotNull(jg4Z0Io9);
        return jg4Z0Io9.mTWLV();
    }

    @Override // Mq.LNd998w
    public long ivfTYNl(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (Mq.XbU7b.aXYSYCVY(response)) {
            return Hq.Lx1jI.q1ORKN(response);
        }
        return 0L;
    }

    @Override // Mq.LNd998w
    public Response.Builder oZ7qYn(boolean z10) throws IOException {
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        if (jg4Z0Io9 == null) {
            throw new IOException("stream wasn't created");
        }
        Response.Builder builderAXYSYCVY = dUI84.aXYSYCVY(jg4Z0Io9.nyeBEo(z10), this.ivfTYNl);
        if (z10 && builderAXYSYCVY.getCode() == 100) {
            return null;
        }
        return builderAXYSYCVY;
    }

    @Override // Mq.LNd998w
    public void osx7Pl0E(Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.zDWsfFRp != null) {
            return;
        }
        this.zDWsfFRp = this.eLbhX59K.r5PETn(dUI84.eszJ2B0a(request), request.body() != null);
        if (this.osx7Pl0E) {
            Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
            Intrinsics.checkNotNull(jg4Z0Io9);
            jg4Z0Io9.dUI84(AAnYcst.CANCEL);
            throw new IOException("Canceled");
        }
        Jg4Z0Io9 jg4Z0Io10 = this.zDWsfFRp;
        Intrinsics.checkNotNull(jg4Z0Io10);
        ECK8f eCK8fSMxPLer = jg4Z0Io10.sMxPLer();
        long jOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        eCK8fSMxPLer.oZ7qYn(jOsx7Pl0E, timeUnit);
        Jg4Z0Io9 jg4Z0Io11 = this.zDWsfFRp;
        Intrinsics.checkNotNull(jg4Z0Io11);
        jg4Z0Io11.gA0EO().oZ7qYn(this.aXYSYCVY.oZ7qYn(), timeUnit);
    }

    @Override // Mq.LNd998w
    public Mq.LNd998w.MY3jR rjljd6i() {
        return this.eszJ2B0a;
    }

    @Override // Mq.LNd998w
    public void zDWsfFRp() {
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        Intrinsics.checkNotNull(jg4Z0Io9);
        jg4Z0Io9.yxejkub().close();
    }

    @Override // Mq.LNd998w
    public Headers zPJpxWz() {
        Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
        Intrinsics.checkNotNull(jg4Z0Io9);
        return jg4Z0Io9.wtGiK9b();
    }
}
