package Xq;

import Lq.SFMiYa;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg implements WebSocket, Lx1jI.MY3jR {
    public static final AAnYcst eTQUrp = new AAnYcst(null);
    public static final List nyeBEo = CollectionsKt.listOf(Protocol.HTTP_1_1);
    public final WebSocketListener aXYSYCVY;
    public boolean bsO5Vo;
    public int c1pvtY;
    public final long dUI84;
    public int eImdmIyv;
    public final Random eLbhX59K;
    public final Request eszJ2B0a;
    public HicDZW ivfTYNl;
    public long jAM6dcNA;
    public boolean mK94T;
    public final ArrayDeque mTWLV;
    public String n84TFkA9;
    public final String oZ7qYn;
    public long osx7Pl0E;
    public int oyaOvpOs;
    public Bv3FS q1ORKN;
    public Lx1jI qLLw0g;
    public final ArrayDeque rJCQt16;
    public Call rjljd6i;
    public boolean rtsRj;
    public int sMxPLer;
    public Kq.RFQ3AA8 uTIfLNK0;
    public String uYRSwDm;
    public LNd998w yxejkub;
    public final long zDWsfFRp;
    public Kq.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w implements Closeable {
        public final p090cr.XbU7b gmzPK;
        public final boolean njNibPNp;
        public final p090cr.W7Cnq5 vo5p9AUA;

        public LNd998w(boolean z10, p090cr.W7Cnq5 source, p090cr.XbU7b sink) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            this.njNibPNp = z10;
            this.vo5p9AUA = source;
            this.gmzPK = sink;
        }

        public final p090cr.W7Cnq5 dUI84() {
            return this.vo5p9AUA;
        }

        public abstract void eszJ2B0a();

        public final boolean ivfTYNl() {
            return this.njNibPNp;
        }

        public final p090cr.XbU7b osx7Pl0E() {
            return this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final p090cr.GU39Hcg aXYSYCVY;
        public final long eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, p090cr.GU39Hcg gU39Hcg, long j10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = j10;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final p090cr.GU39Hcg eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final long eszJ2B0a() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends Kq.MY3jR {
        public N1vNRFSd() {
            super(GU39Hcg.this.uYRSwDm + " writer", false, 2, null);
        }

        @Override // Kq.MY3jR
        public long osx7Pl0E() {
            try {
                return GU39Hcg.this.wtGiK9b() ? 0L : -1L;
            } catch (IOException e10) {
                GU39Hcg.jAM6dcNA(GU39Hcg.this, e10, null, true, 2, null);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final p090cr.GU39Hcg aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, p090cr.GU39Hcg data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = data;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final p090cr.GU39Hcg eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Callback {
        public final /* synthetic */ Request vo5p9AUA;

        public XbU7b(Request request) {
            this.vo5p9AUA = request;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            GU39Hcg.jAM6dcNA(GU39Hcg.this, e10, null, false, 6, null);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws Throwable {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            Lq.GU39Hcg exchange = response.getExchange();
            try {
                GU39Hcg.this.uYRSwDm(response, exchange);
                Intrinsics.checkNotNull(exchange);
                LNd998w lNd998wMTWLV = exchange.mTWLV();
                HicDZW hicDZWEszJ2B0a = HicDZW.dUI84.eszJ2B0a(response.headers());
                GU39Hcg.this.ivfTYNl = hicDZWEszJ2B0a;
                if (!GU39Hcg.this.c1pvtY(hicDZWEszJ2B0a)) {
                    GU39Hcg gU39Hcg = GU39Hcg.this;
                    synchronized (gU39Hcg) {
                        gU39Hcg.rJCQt16.clear();
                        gU39Hcg.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                GU39Hcg.this.bsO5Vo(Hq.Lx1jI.eLbhX59K + " WebSocket " + this.vo5p9AUA.url().redact(), lNd998wMTWLV);
                GU39Hcg.this.eImdmIyv(response);
            } catch (IOException e10) {
                GU39Hcg.jAM6dcNA(GU39Hcg.this, e10, response, false, 4, null);
                Hq.GU39Hcg.osx7Pl0E(response);
                if (exchange != null) {
                    exchange.eImdmIyv();
                }
            }
        }
    }

    public GU39Hcg(Kq.LNd998w taskRunner, Request originalRequest, WebSocketListener listener, Random random, long j10, HicDZW hicDZW, long j11, long j12) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(random, "random");
        this.eszJ2B0a = originalRequest;
        this.aXYSYCVY = listener;
        this.eLbhX59K = random;
        this.zDWsfFRp = j10;
        this.ivfTYNl = hicDZW;
        this.osx7Pl0E = j11;
        this.dUI84 = j12;
        this.uTIfLNK0 = taskRunner.qLLw0g();
        this.mTWLV = new ArrayDeque();
        this.rJCQt16 = new ArrayDeque();
        this.oyaOvpOs = -1;
        if (!Intrinsics.areEqual("GET", originalRequest.method())) {
            throw new IllegalArgumentException(("Request must be GET: " + originalRequest.method()).toString());
        }
        cr.GU39Hcg.MY3jR mY3jR = p090cr.GU39Hcg.Companion;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        Unit unit = Unit.INSTANCE;
        this.oZ7qYn = cr.GU39Hcg.MY3jR.oZ7qYn(mY3jR, bArr, 0, 0, 3, null).base64();
    }

    public static /* synthetic */ void jAM6dcNA(GU39Hcg gU39Hcg, Exception exc, Response response, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            response = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        gU39Hcg.rJCQt16(exc, response, z10);
    }

    public static final Unit n84TFkA9(Bv3FS bv3FS) {
        Hq.GU39Hcg.osx7Pl0E(bv3FS);
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(GU39Hcg gU39Hcg) {
        gU39Hcg.cancel();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit rtsRj(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        Hq.GU39Hcg.osx7Pl0E((Closeable) objectRef.element);
        LNd998w lNd998w = (LNd998w) objectRef2.element;
        if (lNd998w != null) {
            Hq.GU39Hcg.osx7Pl0E(lNd998w);
        }
        return Unit.INSTANCE;
    }

    public static final long sMxPLer(GU39Hcg gU39Hcg, long j10) {
        gU39Hcg.jdF33N();
        return j10;
    }

    @Override // Xq.Lx1jI.MY3jR
    public void aXYSYCVY(int i10, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            if (this.oyaOvpOs != -1) {
                throw new IllegalStateException("already closed");
            }
            this.oyaOvpOs = i10;
            this.n84TFkA9 = reason;
            Unit unit = Unit.INSTANCE;
        }
        this.aXYSYCVY.onClosing(this, i10, reason);
    }

    public final void bsO5Vo(String name, LNd998w streams) throws Throwable {
        Throwable th2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(streams, "streams");
        HicDZW hicDZW = this.ivfTYNl;
        Intrinsics.checkNotNull(hicDZW);
        synchronized (this) {
            try {
                this.uYRSwDm = name;
                this.yxejkub = streams;
                this.q1ORKN = new Bv3FS(streams.ivfTYNl(), streams.osx7Pl0E(), this.eLbhX59K, hicDZW.eszJ2B0a, hicDZW.eszJ2B0a(streams.ivfTYNl()), this.osx7Pl0E);
                this.zPJpxWz = new N1vNRFSd();
                long j10 = this.zDWsfFRp;
                if (j10 != 0) {
                    try {
                        final long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                        this.uTIfLNK0.q1ORKN(name + " ping", nanos, new Function0() { // from class: Xq.XbU7b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Long.valueOf(GU39Hcg.sMxPLer(this.njNibPNp, nanos));
                            }
                        });
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                if (!this.rJCQt16.isEmpty()) {
                    mK94T();
                }
                Unit unit = Unit.INSTANCE;
                this.qLLw0g = new Lx1jI(streams.ivfTYNl(), streams.dUI84(), this, hicDZW.eszJ2B0a, hicDZW.eszJ2B0a(!streams.ivfTYNl()));
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
    }

    public final boolean c1pvtY(HicDZW hicDZW) {
        if (!hicDZW.osx7Pl0E && hicDZW.aXYSYCVY == null) {
            return hicDZW.zDWsfFRp == null || new IntRange(8, 15).contains(hicDZW.zDWsfFRp.intValue());
        }
        return false;
    }

    @Override // okhttp3.WebSocket
    public void cancel() {
        Call call = this.rjljd6i;
        Intrinsics.checkNotNull(call);
        call.cancel();
    }

    @Override // okhttp3.WebSocket
    public boolean close(int i10, String str) {
        return yxejkub(i10, str, this.dUI84);
    }

    public final void eImdmIyv(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            this.aXYSYCVY.onOpen(this, response);
            while (this.oyaOvpOs == -1) {
                Lx1jI lx1jI = this.qLLw0g;
                Intrinsics.checkNotNull(lx1jI);
                lx1jI.eszJ2B0a();
            }
        } catch (Exception e10) {
            jAM6dcNA(this, e10, null, false, 6, null);
        } finally {
            oyaOvpOs();
        }
    }

    @Override // Xq.Lx1jI.MY3jR
    public void eLbhX59K(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.aXYSYCVY.onMessage(this, text);
    }

    public final synchronized boolean eTQUrp(p090cr.GU39Hcg gU39Hcg, int i10) {
        if (!this.bsO5Vo && !this.rtsRj) {
            if (this.jAM6dcNA + ((long) gU39Hcg.size()) > 16777216) {
                close(1001, null);
                return false;
            }
            this.jAM6dcNA += (long) gU39Hcg.size();
            this.rJCQt16.add(new RFQ3AA8(i10, gU39Hcg));
            mK94T();
            return true;
        }
        return false;
    }

    @Override // Xq.Lx1jI.MY3jR
    public void eszJ2B0a(p090cr.GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.aXYSYCVY.onMessage(this, bytes);
    }

    @Override // Xq.Lx1jI.MY3jR
    public synchronized void ivfTYNl(p090cr.GU39Hcg payload) {
        try {
            Intrinsics.checkNotNullParameter(payload, "payload");
            if (!this.bsO5Vo && (!this.rtsRj || !this.rJCQt16.isEmpty())) {
                this.mTWLV.add(payload);
                mK94T();
                this.c1pvtY++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void jdF33N() {
        synchronized (this) {
            try {
                if (this.bsO5Vo) {
                    return;
                }
                Bv3FS bv3FS = this.q1ORKN;
                if (bv3FS == null) {
                    return;
                }
                int i10 = this.mK94T ? this.sMxPLer : -1;
                this.sMxPLer++;
                this.mK94T = true;
                Unit unit = Unit.INSTANCE;
                if (i10 == -1) {
                    try {
                        bv3FS.dUI84(p090cr.GU39Hcg.EMPTY);
                        return;
                    } catch (IOException e10) {
                        jAM6dcNA(this, e10, null, true, 2, null);
                        return;
                    }
                }
                jAM6dcNA(this, new SocketTimeoutException("sent ping but didn't receive pong within " + this.zDWsfFRp + "ms (after " + (i10 - 1) + " successful ping/pongs)"), null, true, 2, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void mK94T() {
        if (!Hq.Lx1jI.aXYSYCVY || Thread.holdsLock(this)) {
            Kq.MY3jR mY3jR = this.zPJpxWz;
            if (mY3jR != null) {
                Kq.RFQ3AA8.uTIfLNK0(this.uTIfLNK0, mY3jR, 0L, 2, null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public final void mTWLV(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        if (this.eszJ2B0a.header("Sec-WebSocket-Extensions") != null) {
            jAM6dcNA(this, new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null, false, 6, null);
            return;
        }
        OkHttpClient okHttpClientBuild = client.newBuilder().eventListener(EventListener.NONE).protocols(nyeBEo).build();
        Request requestBuild = this.eszJ2B0a.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.oZ7qYn).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
        SFMiYa sFMiYa = new SFMiYa(okHttpClientBuild, requestBuild, true);
        this.rjljd6i = sFMiYa;
        Intrinsics.checkNotNull(sFMiYa);
        sFMiYa.enqueue(new XbU7b(requestBuild));
    }

    public final void oyaOvpOs() {
        boolean z10;
        int i10;
        String str;
        Lx1jI lx1jI;
        LNd998w lNd998w;
        synchronized (this) {
            try {
                z10 = this.bsO5Vo;
                i10 = this.oyaOvpOs;
                str = this.n84TFkA9;
                lx1jI = this.qLLw0g;
                this.qLLw0g = null;
                if (this.rtsRj && this.rJCQt16.isEmpty()) {
                    final Bv3FS bv3FS = this.q1ORKN;
                    if (bv3FS != null) {
                        this.q1ORKN = null;
                        Kq.RFQ3AA8.zDWsfFRp(this.uTIfLNK0, this.uYRSwDm + " writer close", 0L, false, new Function0() { // from class: Xq.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GU39Hcg.n84TFkA9(bv3FS);
                            }
                        }, 2, null);
                    }
                    this.uTIfLNK0.rJCQt16();
                }
                lNd998w = this.q1ORKN == null ? this.yxejkub : null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z10 && lNd998w != null && this.oyaOvpOs != -1) {
            WebSocketListener webSocketListener = this.aXYSYCVY;
            Intrinsics.checkNotNull(str);
            webSocketListener.onClosed(this, i10, str);
        }
        if (lx1jI != null) {
            Hq.GU39Hcg.osx7Pl0E(lx1jI);
        }
        if (lNd998w != null) {
            Hq.GU39Hcg.osx7Pl0E(lNd998w);
        }
    }

    @Override // okhttp3.WebSocket
    public synchronized long queueSize() {
        return this.jAM6dcNA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, Xq.Bv3FS] */
    public final void rJCQt16(Exception e10, Response response, boolean z10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        synchronized (this) {
            try {
                if (this.bsO5Vo) {
                    return;
                }
                this.bsO5Vo = true;
                LNd998w lNd998w = this.yxejkub;
                ?? r10 = this.q1ORKN;
                objectRef2.element = r10;
                T t10 = 0;
                t10 = 0;
                this.q1ORKN = null;
                if (r10 != 0 && this.qLLw0g == null) {
                    t10 = lNd998w;
                }
                objectRef.element = t10;
                if (!z10 && objectRef2.element != 0) {
                    Kq.RFQ3AA8.zDWsfFRp(this.uTIfLNK0, this.uYRSwDm + " writer close", 0L, false, new Function0() { // from class: Xq.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GU39Hcg.rtsRj(objectRef2, objectRef);
                        }
                    }, 2, null);
                }
                this.uTIfLNK0.rJCQt16();
                Unit unit = Unit.INSTANCE;
                try {
                    this.aXYSYCVY.onFailure(this, e10, response);
                } finally {
                    if (lNd998w != null) {
                        lNd998w.eszJ2B0a();
                    }
                    if (z10) {
                        Bv3FS bv3FS = (Bv3FS) objectRef2.element;
                        if (bv3FS != null) {
                            Hq.GU39Hcg.osx7Pl0E(bv3FS);
                        }
                        LNd998w lNd998w2 = (LNd998w) objectRef.element;
                        if (lNd998w2 != null) {
                            Hq.GU39Hcg.osx7Pl0E(lNd998w2);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // okhttp3.WebSocket
    public Request request() {
        return this.eszJ2B0a;
    }

    @Override // okhttp3.WebSocket
    public boolean send(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return eTQUrp(p090cr.GU39Hcg.Companion.zDWsfFRp(text), 1);
    }

    public final void uYRSwDm(Response response, Lq.GU39Hcg gU39Hcg) throws ProtocolException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.code() + ' ' + response.message() + '\'');
        }
        String strHeader$default = Response.header$default(response, "Connection", null, 2, null);
        if (!StringsKt.equals("Upgrade", strHeader$default, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strHeader$default + '\'');
        }
        String strHeader$default2 = Response.header$default(response, "Upgrade", null, 2, null);
        if (!StringsKt.equals("websocket", strHeader$default2, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strHeader$default2 + '\'');
        }
        String strHeader$default3 = Response.header$default(response, "Sec-WebSocket-Accept", null, 2, null);
        String strBase64 = p090cr.GU39Hcg.Companion.zDWsfFRp(this.oZ7qYn + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
        if (Intrinsics.areEqual(strBase64, strHeader$default3)) {
            if (gU39Hcg == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strBase64 + "' but was '" + strHeader$default3 + '\'');
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[Catch: all -> 0x0091, TRY_ENTER, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5 A[Catch: all -> 0x0091, TRY_ENTER, TryCatch #0 {all -> 0x0091, blocks: (B:34:0x0088, B:37:0x0093, B:39:0x0097, B:40:0x00a7, B:42:0x00b6, B:45:0x00b9, B:46:0x00ba, B:47:0x00bb, B:49:0x00bf, B:51:0x00d1, B:58:0x00e5, B:59:0x00ea, B:41:0x00a8), top: B:67:0x0086, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final boolean wtGiK9b() {
        Object obj;
        String str;
        int i10;
        ?? r10;
        ?? r11;
        RFQ3AA8 rfq3aa8;
        synchronized (this) {
            try {
                if (this.bsO5Vo) {
                    return false;
                }
                Bv3FS bv3FS = this.q1ORKN;
                Object objPoll = this.mTWLV.poll();
                Object obj2 = null;
                try {
                    if (objPoll == null) {
                        Object objPoll2 = this.rJCQt16.poll();
                        if (objPoll2 instanceof MY3jR) {
                            int i11 = this.oyaOvpOs;
                            str = this.n84TFkA9;
                            if (i11 != -1) {
                                Bv3FS bv3FS2 = this.q1ORKN;
                                this.q1ORKN = null;
                                if (bv3FS2 != null && this.qLLw0g == null) {
                                    obj2 = this.yxejkub;
                                }
                                this.uTIfLNK0.rJCQt16();
                                i10 = i11;
                                r11 = obj2;
                                obj2 = objPoll2;
                                r10 = bv3FS2;
                            } else {
                                long jEszJ2B0a = ((MY3jR) objPoll2).eszJ2B0a();
                                Kq.RFQ3AA8.zDWsfFRp(this.uTIfLNK0, this.uYRSwDm + " cancel", TimeUnit.MILLISECONDS.toNanos(jEszJ2B0a), false, new Function0() { // from class: Xq.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return GU39Hcg.nyeBEo(this.njNibPNp);
                                    }
                                }, 4, null);
                                r10 = 0;
                                obj2 = objPoll2;
                                i10 = i11;
                                r11 = 0;
                            }
                        } else {
                            if (objPoll2 == null) {
                                return false;
                            }
                            obj = null;
                            str = null;
                            obj2 = objPoll2;
                        }
                        Unit unit = Unit.INSTANCE;
                        if (objPoll != null) {
                            Intrinsics.checkNotNull(bv3FS);
                            bv3FS.oZ7qYn((p090cr.GU39Hcg) objPoll);
                        } else if (obj2 instanceof RFQ3AA8) {
                            rfq3aa8 = (RFQ3AA8) obj2;
                            Intrinsics.checkNotNull(bv3FS);
                            bv3FS.osx7Pl0E(rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a());
                            synchronized (this) {
                                this.jAM6dcNA -= (long) rfq3aa8.eszJ2B0a().size();
                            }
                        } else {
                            if (obj2 instanceof MY3jR) {
                                throw new AssertionError();
                            }
                            MY3jR mY3jR = (MY3jR) obj2;
                            Intrinsics.checkNotNull(bv3FS);
                            bv3FS.eszJ2B0a(mY3jR.aXYSYCVY(), mY3jR.eLbhX59K());
                            if (r11 != 0) {
                                WebSocketListener webSocketListener = this.aXYSYCVY;
                                Intrinsics.checkNotNull(str);
                                webSocketListener.onClosed(this, i10, str);
                            }
                        }
                        if (r10 != 0) {
                            Hq.GU39Hcg.osx7Pl0E(r10);
                        }
                        if (r11 != 0) {
                            Hq.GU39Hcg.osx7Pl0E(r11);
                        }
                        return true;
                    }
                    obj = null;
                    str = null;
                    if (objPoll != null) {
                        Intrinsics.checkNotNull(bv3FS);
                        bv3FS.oZ7qYn((p090cr.GU39Hcg) objPoll);
                    } else if (obj2 instanceof RFQ3AA8) {
                        rfq3aa8 = (RFQ3AA8) obj2;
                        Intrinsics.checkNotNull(bv3FS);
                        bv3FS.osx7Pl0E(rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a());
                        synchronized (this) {
                            this.jAM6dcNA -= (long) rfq3aa8.eszJ2B0a().size();
                        }
                    } else {
                        if (obj2 instanceof MY3jR) {
                            throw new AssertionError();
                        }
                        MY3jR mY3jR2 = (MY3jR) obj2;
                        Intrinsics.checkNotNull(bv3FS);
                        bv3FS.eszJ2B0a(mY3jR2.aXYSYCVY(), mY3jR2.eLbhX59K());
                        if (r11 != 0) {
                            WebSocketListener webSocketListener2 = this.aXYSYCVY;
                            Intrinsics.checkNotNull(str);
                            webSocketListener2.onClosed(this, i10, str);
                        }
                    }
                    if (r10 != 0) {
                        Hq.GU39Hcg.osx7Pl0E(r10);
                    }
                    if (r11 != 0) {
                        Hq.GU39Hcg.osx7Pl0E(r11);
                    }
                    return true;
                } catch (Throwable th2) {
                    if (r10 != 0) {
                        Hq.GU39Hcg.osx7Pl0E(r10);
                    }
                    if (r11 != 0) {
                        Hq.GU39Hcg.osx7Pl0E(r11);
                    }
                    throw th2;
                }
                i10 = -1;
                r10 = str;
                r11 = obj;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized boolean yxejkub(int i10, String str, long j10) {
        p090cr.GU39Hcg gU39HcgZDWsfFRp;
        try {
            JQAVH.eszJ2B0a.eLbhX59K(i10);
            if (str != null) {
                gU39HcgZDWsfFRp = p090cr.GU39Hcg.Companion.zDWsfFRp(str);
                if (gU39HcgZDWsfFRp.size() > 123) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
                }
            } else {
                gU39HcgZDWsfFRp = null;
            }
            if (!this.bsO5Vo && !this.rtsRj) {
                this.rtsRj = true;
                this.rJCQt16.add(new MY3jR(i10, gU39HcgZDWsfFRp, j10));
                mK94T();
                return true;
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Xq.Lx1jI.MY3jR
    public synchronized void zDWsfFRp(p090cr.GU39Hcg payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.eImdmIyv++;
        this.mK94T = false;
    }

    @Override // okhttp3.WebSocket
    public boolean send(p090cr.GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return eTQUrp(bytes, 2);
    }
}
