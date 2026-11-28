package Nq;

import Hq.GU39Hcg;
import Hq.Lx1jI;
import Mq.Bv3FS;
import Mq.JQAVH;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import p090cr.ECK8f;
import p090cr.FsJiNjAN;
import p090cr.Kuh1mAB7;
import p090cr.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst implements Mq.LNd998w {
    public static final LNd998w oZ7qYn = new LNd998w(null);
    public static final Headers rjljd6i = Headers.INSTANCE.of("OkHttp-Response-Body", "Truncated");
    public final Mq.LNd998w.MY3jR aXYSYCVY;
    public Headers dUI84;
    public final p090cr.W7Cnq5 eLbhX59K;
    public final OkHttpClient eszJ2B0a;
    public int ivfTYNl;
    public final Nq.MY3jR osx7Pl0E;
    public final p090cr.XbU7b zDWsfFRp;

    /* JADX INFO: renamed from: Nq.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0130AAnYcst implements FsJiNjAN {
        public final VI3TfJlk njNibPNp;
        public boolean vo5p9AUA;

        public C0130AAnYcst() {
            this.njNibPNp = new VI3TfJlk(AAnYcst.this.zDWsfFRp.timeout());
        }

        @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = true;
            AAnYcst.this.zDWsfFRp.p5ixf7A("0\r\n\r\n");
            AAnYcst.this.oyaOvpOs(this.njNibPNp);
            AAnYcst.this.ivfTYNl = 3;
        }

        @Override // p090cr.FsJiNjAN, java.io.Flushable
        public synchronized void flush() {
            if (this.vo5p9AUA) {
                return;
            }
            AAnYcst.this.zDWsfFRp.flush();
        }

        @Override // p090cr.FsJiNjAN
        public ECK8f timeout() {
            return this.njNibPNp;
        }

        @Override // p090cr.FsJiNjAN
        public void write(p090cr.N1vNRFSd source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.vo5p9AUA) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            AAnYcst.this.zDWsfFRp.ixFdeR(j10);
            AAnYcst.this.zDWsfFRp.p5ixf7A("\r\n");
            AAnYcst.this.zDWsfFRp.write(source, j10);
            AAnYcst.this.zDWsfFRp.p5ixf7A("\r\n");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class MY3jR implements Kuh1mAB7 {
        public boolean gmzPK;
        public final HttpUrl njNibPNp;
        public final VI3TfJlk vo5p9AUA;
        public final /* synthetic */ AAnYcst zYD7SXW6;

        public MY3jR(AAnYcst aAnYcst, HttpUrl url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.zYD7SXW6 = aAnYcst;
            this.njNibPNp = url;
            this.vo5p9AUA = new VI3TfJlk(aAnYcst.eLbhX59K.getTimeout());
        }

        public final boolean eszJ2B0a() {
            return this.gmzPK;
        }

        public final void ivfTYNl(Headers trailers) {
            OkHttpClient okHttpClient;
            CookieJar cookieJar;
            Intrinsics.checkNotNullParameter(trailers, "trailers");
            if (this.zYD7SXW6.ivfTYNl == 6) {
                return;
            }
            if (this.zYD7SXW6.ivfTYNl != 5) {
                throw new IllegalStateException("state: " + this.zYD7SXW6.ivfTYNl);
            }
            this.zYD7SXW6.oyaOvpOs(this.vo5p9AUA);
            this.zYD7SXW6.dUI84 = trailers;
            this.zYD7SXW6.ivfTYNl = 6;
            if (trailers.size() <= 0 || (okHttpClient = this.zYD7SXW6.eszJ2B0a) == null || (cookieJar = okHttpClient.cookieJar()) == null) {
                return;
            }
            Mq.XbU7b.osx7Pl0E(cookieJar, this.njNibPNp, trailers);
        }

        public final void osx7Pl0E(boolean z10) {
            this.gmzPK = z10;
        }

        @Override // p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return this.zYD7SXW6.eLbhX59K.read(sink, j10);
            } catch (IOException e10) {
                this.zYD7SXW6.rjljd6i().zDWsfFRp();
                ivfTYNl(AAnYcst.rjljd6i);
                throw e10;
            }
        }

        @Override // p090cr.Kuh1mAB7
        /* JADX INFO: renamed from: timeout */
        public ECK8f getTimeout() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends MY3jR {
        public final /* synthetic */ AAnYcst fdmP9GD;
        public long xINpNt2d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(AAnYcst aAnYcst, HttpUrl url, long j10) {
            super(aAnYcst, url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.fdmP9GD = aAnYcst;
            this.xINpNt2d = j10;
            if (j10 == 0) {
                ivfTYNl(Headers.EMPTY);
            }
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            if (eszJ2B0a()) {
                return;
            }
            if (this.xINpNt2d != 0 && !Lx1jI.zPJpxWz(this, 100, TimeUnit.MILLISECONDS)) {
                this.fdmP9GD.rjljd6i().zDWsfFRp();
                ivfTYNl(AAnYcst.rjljd6i);
            }
            osx7Pl0E(true);
        }

        @Override // Nq.AAnYcst.MY3jR, p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (eszJ2B0a()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.xINpNt2d;
            if (j11 == 0) {
                return -1L;
            }
            long j12 = super.read(sink, Math.min(j11, j10));
            if (j12 == -1) {
                this.fdmP9GD.rjljd6i().zDWsfFRp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                ivfTYNl(AAnYcst.rjljd6i);
                throw protocolException;
            }
            long j13 = this.xINpNt2d - j12;
            this.xINpNt2d = j13;
            if (j13 == 0) {
                ivfTYNl(Headers.EMPTY);
            }
            return j12;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends MY3jR {
        public boolean fdmP9GD;
        public final /* synthetic */ AAnYcst vskcqLTQ;
        public long xINpNt2d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AAnYcst aAnYcst, HttpUrl url) {
            super(aAnYcst, url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.vskcqLTQ = aAnYcst;
            this.xINpNt2d = -1L;
            this.fdmP9GD = true;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            if (eszJ2B0a()) {
                return;
            }
            if (this.fdmP9GD && !Lx1jI.zPJpxWz(this, 100, TimeUnit.MILLISECONDS)) {
                this.vskcqLTQ.rjljd6i().zDWsfFRp();
                ivfTYNl(AAnYcst.rjljd6i);
            }
            osx7Pl0E(true);
        }

        public final void dUI84() throws ProtocolException {
            if (this.xINpNt2d != -1) {
                this.vskcqLTQ.eLbhX59K.lAA5v0F();
            }
            try {
                this.xINpNt2d = this.vskcqLTQ.eLbhX59K.pe41HzYS();
                String string = StringsKt.trim((CharSequence) this.vskcqLTQ.eLbhX59K.lAA5v0F()).toString();
                if (this.xINpNt2d >= 0 && (string.length() <= 0 || StringsKt.startsWith$default(string, ";", false, 2, (Object) null))) {
                    if (this.xINpNt2d == 0) {
                        this.fdmP9GD = false;
                        ivfTYNl(this.vskcqLTQ.osx7Pl0E.eszJ2B0a());
                        return;
                    }
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.xINpNt2d + string + Typography.quote);
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // Nq.AAnYcst.MY3jR, p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (eszJ2B0a()) {
                throw new IllegalStateException("closed");
            }
            if (!this.fdmP9GD) {
                return -1L;
            }
            long j11 = this.xINpNt2d;
            if (j11 == 0 || j11 == -1) {
                dUI84();
                if (!this.fdmP9GD) {
                    return -1L;
                }
            }
            long j12 = super.read(sink, Math.min(j10, this.xINpNt2d));
            if (j12 != -1) {
                this.xINpNt2d -= j12;
                return j12;
            }
            this.vskcqLTQ.rjljd6i().zDWsfFRp();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            ivfTYNl(AAnYcst.rjljd6i);
            throw protocolException;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends MY3jR {
        public final /* synthetic */ AAnYcst fdmP9GD;
        public boolean xINpNt2d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(AAnYcst aAnYcst, HttpUrl url) {
            super(aAnYcst, url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.fdmP9GD = aAnYcst;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            if (eszJ2B0a()) {
                return;
            }
            if (!this.xINpNt2d) {
                ivfTYNl(AAnYcst.rjljd6i);
            }
            osx7Pl0E(true);
        }

        @Override // Nq.AAnYcst.MY3jR, p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (eszJ2B0a()) {
                throw new IllegalStateException("closed");
            }
            if (this.xINpNt2d) {
                return -1L;
            }
            long j11 = super.read(sink, j10);
            if (j11 != -1) {
                return j11;
            }
            this.xINpNt2d = true;
            ivfTYNl(Headers.EMPTY);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b implements FsJiNjAN {
        public final VI3TfJlk njNibPNp;
        public boolean vo5p9AUA;

        public XbU7b() {
            this.njNibPNp = new VI3TfJlk(AAnYcst.this.zDWsfFRp.timeout());
        }

        @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = true;
            AAnYcst.this.oyaOvpOs(this.njNibPNp);
            AAnYcst.this.ivfTYNl = 3;
        }

        @Override // p090cr.FsJiNjAN, java.io.Flushable
        public void flush() {
            if (this.vo5p9AUA) {
                return;
            }
            AAnYcst.this.zDWsfFRp.flush();
        }

        @Override // p090cr.FsJiNjAN
        public ECK8f timeout() {
            return this.njNibPNp;
        }

        @Override // p090cr.FsJiNjAN
        public void write(p090cr.N1vNRFSd source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.vo5p9AUA) {
                throw new IllegalStateException("closed");
            }
            GU39Hcg.ivfTYNl(source.size(), 0L, j10);
            AAnYcst.this.zDWsfFRp.write(source, j10);
        }
    }

    public AAnYcst(OkHttpClient okHttpClient, Mq.LNd998w.MY3jR carrier, p090cr.W7Cnq5 source, p090cr.XbU7b sink) {
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.eszJ2B0a = okHttpClient;
        this.aXYSYCVY = carrier;
        this.eLbhX59K = source;
        this.zDWsfFRp = sink;
        this.osx7Pl0E = new Nq.MY3jR(source);
    }

    @Override // Mq.LNd998w
    public FsJiNjAN aXYSYCVY(Request request, long j10) throws ProtocolException {
        Intrinsics.checkNotNullParameter(request, "request");
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody != null && requestBodyBody.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (n84TFkA9(request)) {
            return sMxPLer();
        }
        if (j10 != -1) {
            return mK94T();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public final boolean bsO5Vo(Response response) {
        return StringsKt.equals("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true);
    }

    public final Kuh1mAB7 c1pvtY(HttpUrl httpUrl) {
        if (this.ivfTYNl == 4) {
            this.ivfTYNl = 5;
            return new RFQ3AA8(this, httpUrl);
        }
        throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
    }

    @Override // Mq.LNd998w
    public void cancel() {
        rjljd6i().cancel();
    }

    @Override // Mq.LNd998w
    public boolean dUI84() {
        return this.ivfTYNl == 6;
    }

    public final Kuh1mAB7 eImdmIyv(HttpUrl httpUrl, long j10) {
        if (this.ivfTYNl == 4) {
            this.ivfTYNl = 5;
            return new N1vNRFSd(this, httpUrl, j10);
        }
        throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
    }

    @Override // Mq.LNd998w
    public void eLbhX59K() {
        this.zDWsfFRp.flush();
    }

    public final Kuh1mAB7 eTQUrp(HttpUrl httpUrl) {
        if (this.ivfTYNl == 4) {
            this.ivfTYNl = 5;
            rjljd6i().zDWsfFRp();
            return new W7Cnq5(this, httpUrl);
        }
        throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
    }

    @Override // Mq.LNd998w
    public Kuh1mAB7 eszJ2B0a(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!Mq.XbU7b.aXYSYCVY(response)) {
            return eImdmIyv(response.request().url(), 0L);
        }
        if (bsO5Vo(response)) {
            return c1pvtY(response.request().url());
        }
        long jQ1ORKN = Lx1jI.q1ORKN(response);
        return jQ1ORKN != -1 ? eImdmIyv(response.request().url(), jQ1ORKN) : eTQUrp(response.request().url());
    }

    @Override // Mq.LNd998w
    public long ivfTYNl(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!Mq.XbU7b.aXYSYCVY(response)) {
            return 0L;
        }
        if (bsO5Vo(response)) {
            return -1L;
        }
        return Lx1jI.q1ORKN(response);
    }

    public final FsJiNjAN mK94T() {
        if (this.ivfTYNl == 1) {
            this.ivfTYNl = 2;
            return new XbU7b();
        }
        throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
    }

    public final boolean n84TFkA9(Request request) {
        return StringsKt.equals("chunked", request.header("Transfer-Encoding"), true);
    }

    public final void nyeBEo(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long jQ1ORKN = Lx1jI.q1ORKN(response);
        if (jQ1ORKN == -1) {
            return;
        }
        Kuh1mAB7 kuh1mAB7EImdmIyv = eImdmIyv(response.request().url(), jQ1ORKN);
        Lx1jI.jAM6dcNA(kuh1mAB7EImdmIyv, IntCompanionObject.MAX_VALUE, TimeUnit.MILLISECONDS);
        kuh1mAB7EImdmIyv.close();
    }

    @Override // Mq.LNd998w
    public Response.Builder oZ7qYn(boolean z10) throws IOException {
        int i10 = this.ivfTYNl;
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
        }
        try {
            Bv3FS bv3FSEszJ2B0a = Bv3FS.zDWsfFRp.eszJ2B0a(this.osx7Pl0E.aXYSYCVY());
            Response.Builder builderHeaders = new Response.Builder().protocol(bv3FSEszJ2B0a.eszJ2B0a).code(bv3FSEszJ2B0a.aXYSYCVY).message(bv3FSEszJ2B0a.eLbhX59K).headers(this.osx7Pl0E.eszJ2B0a());
            if (z10 && bv3FSEszJ2B0a.aXYSYCVY == 100) {
                return null;
            }
            int i11 = bv3FSEszJ2B0a.aXYSYCVY;
            if (i11 == 100) {
                this.ivfTYNl = 3;
                return builderHeaders;
            }
            if (102 > i11 || i11 >= 200) {
                this.ivfTYNl = 4;
                return builderHeaders;
            }
            this.ivfTYNl = 3;
            return builderHeaders;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + rjljd6i().osx7Pl0E().address().url().redact(), e10);
        }
    }

    @Override // Mq.LNd998w
    public void osx7Pl0E(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        JQAVH jqavh = JQAVH.eszJ2B0a;
        Proxy.Type type = rjljd6i().osx7Pl0E().proxy().type();
        Intrinsics.checkNotNullExpressionValue(type, "type(...)");
        wtGiK9b(request.headers(), jqavh.eszJ2B0a(request, type));
    }

    public final void oyaOvpOs(VI3TfJlk vI3TfJlk) {
        ECK8f eCK8fZPJpxWz = vI3TfJlk.zPJpxWz();
        vI3TfJlk.qLLw0g(ECK8f.osx7Pl0E);
        eCK8fZPJpxWz.aXYSYCVY();
        eCK8fZPJpxWz.eLbhX59K();
    }

    @Override // Mq.LNd998w
    public Mq.LNd998w.MY3jR rjljd6i() {
        return this.aXYSYCVY;
    }

    public final FsJiNjAN sMxPLer() {
        if (this.ivfTYNl == 1) {
            this.ivfTYNl = 2;
            return new C0130AAnYcst();
        }
        throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
    }

    public final void wtGiK9b(Headers headers, String requestLine) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        if (this.ivfTYNl != 0) {
            throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
        }
        this.zDWsfFRp.p5ixf7A(requestLine).p5ixf7A("\r\n");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.zDWsfFRp.p5ixf7A(headers.name(i10)).p5ixf7A(": ").p5ixf7A(headers.value(i10)).p5ixf7A("\r\n");
        }
        this.zDWsfFRp.p5ixf7A("\r\n");
        this.ivfTYNl = 1;
    }

    @Override // Mq.LNd998w
    public void zDWsfFRp() {
        this.zDWsfFRp.flush();
    }

    @Override // Mq.LNd998w
    public Headers zPJpxWz() throws IOException {
        Headers headers = this.dUI84;
        if (headers == rjljd6i) {
            throw new IOException("Trailers cannot be read because the response body was truncated");
        }
        if (headers != null) {
            return headers;
        }
        throw new IllegalStateException(("state: " + this.ivfTYNl).toString());
    }
}
