package Lq;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import p090cr.ECK8f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa implements Call, Cloneable {
    public boolean bBHqyf;
    public boolean cOkM2;
    public GU39Hcg ca3iT;
    public HicDZW dNE3s;
    public final RFQ3AA8 fdmP9GD;
    public final boolean gmzPK;
    public U080F i2VlO;
    public final CopyOnWriteArrayList lw3QOa;
    public final OkHttpClient njNibPNp;
    public Object pz7TsV;
    public volatile boolean sRtu3PUY;
    public final Request vo5p9AUA;
    public final AtomicBoolean vskcqLTQ;
    public final EventListener xINpNt2d;
    public boolean xnFvJEz;
    public volatile GU39Hcg ytgMq;
    public final VI3TfJlk zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends WeakReference {
        public final Object eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(SFMiYa referent, Object obj) {
            super(referent);
            Intrinsics.checkNotNullParameter(referent, "referent");
            this.eszJ2B0a = obj;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements Runnable {
        public final /* synthetic */ SFMiYa gmzPK;
        public final Callback njNibPNp;
        public volatile AtomicInteger vo5p9AUA;

        public MY3jR(SFMiYa sFMiYa, Callback responseCallback) {
            Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
            this.gmzPK = sFMiYa;
            this.njNibPNp = responseCallback;
            this.vo5p9AUA = new AtomicInteger(0);
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, RejectedExecutionException rejectedExecutionException, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rejectedExecutionException = null;
            }
            mY3jR.aXYSYCVY(rejectedExecutionException);
        }

        public final void aXYSYCVY(RejectedExecutionException rejectedExecutionException) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
            interruptedIOException.initCause(rejectedExecutionException);
            this.gmzPK.sMxPLer(interruptedIOException);
            this.njNibPNp.onFailure(this.gmzPK, interruptedIOException);
        }

        public final void dUI84(MY3jR other) {
            Intrinsics.checkNotNullParameter(other, "other");
            this.vo5p9AUA = other.vo5p9AUA;
        }

        public final void eszJ2B0a(ExecutorService executorService) {
            Intrinsics.checkNotNullParameter(executorService, "executorService");
            Hq.Lx1jI.ivfTYNl(this.gmzPK.rjljd6i().dispatcher());
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    aXYSYCVY(e10);
                    this.gmzPK.rjljd6i().dispatcher().finished$okhttp(this);
                }
            } catch (Throwable th2) {
                this.gmzPK.rjljd6i().dispatcher().finished$okhttp(this);
                throw th2;
            }
        }

        public final AtomicInteger ivfTYNl() {
            return this.vo5p9AUA;
        }

        public final String osx7Pl0E() {
            return this.gmzPK.rJCQt16().url().host();
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th2;
            IOException e10;
            Dispatcher dispatcher;
            String str = "OkHttp " + this.gmzPK.c1pvtY();
            SFMiYa sFMiYa = this.gmzPK;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                sFMiYa.fdmP9GD.n84TFkA9();
                try {
                    try {
                        z10 = true;
                        try {
                            this.njNibPNp.onResponse(sFMiYa, sFMiYa.rtsRj());
                            dispatcher = sFMiYa.rjljd6i().dispatcher();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().q1ORKN("Callback failure for " + sFMiYa.wtGiK9b(), 4, e10);
                            } else {
                                this.njNibPNp.onFailure(sFMiYa, e10);
                            }
                            dispatcher = sFMiYa.rjljd6i().dispatcher();
                        } catch (Throwable th3) {
                            th2 = th3;
                            sFMiYa.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th2);
                                ExceptionsKt.addSuppressed(iOException, th2);
                                this.njNibPNp.onFailure(sFMiYa, iOException);
                            }
                            throw th2;
                        }
                    } catch (IOException e12) {
                        z10 = false;
                        e10 = e12;
                    } catch (Throwable th4) {
                        z10 = false;
                        th2 = th4;
                    }
                    dispatcher.finished$okhttp(this);
                    threadCurrentThread.setName(name);
                } catch (Throwable th5) {
                    sFMiYa.rjljd6i().dispatcher().finished$okhttp(this);
                    throw th5;
                }
            } catch (Throwable th6) {
                threadCurrentThread.setName(name);
                throw th6;
            }
        }

        public final SFMiYa zDWsfFRp() {
            return this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends p090cr.RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // p090cr.RFQ3AA8
        public void eTQUrp() {
            SFMiYa.this.cancel();
        }
    }

    public SFMiYa(OkHttpClient client, Request originalRequest, boolean z10) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        this.njNibPNp = client;
        this.vo5p9AUA = originalRequest;
        this.gmzPK = z10;
        this.zYD7SXW6 = client.connectionPool().getDelegate();
        this.xINpNt2d = client.eventListenerFactory().create(this);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        rfq3aa8.oZ7qYn(client.callTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.fdmP9GD = rfq3aa8;
        this.vskcqLTQ = new AtomicBoolean();
        this.cOkM2 = true;
        this.lw3QOa = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ IOException bsO5Vo(SFMiYa sFMiYa, GU39Hcg gU39Hcg, boolean z10, boolean z11, IOException iOException, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return sFMiYa.n84TFkA9(gU39Hcg, z10, z11, iOException);
    }

    public final String c1pvtY() {
        return this.vo5p9AUA.url().redact();
    }

    @Override // okhttp3.Call
    public void cancel() {
        if (this.sRtu3PUY) {
            return;
        }
        this.sRtu3PUY = true;
        GU39Hcg gU39Hcg = this.ytgMq;
        if (gU39Hcg != null) {
            gU39Hcg.zDWsfFRp();
        }
        Iterator it2 = this.lw3QOa.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ((JmXmcSi.AAnYcst) it2.next()).cancel();
        }
        this.xINpNt2d.canceled(this);
    }

    public final Socket eImdmIyv() {
        U080F u080f = this.i2VlO;
        Intrinsics.checkNotNull(u080f);
        if (Hq.Lx1jI.aXYSYCVY && !Thread.holdsLock(u080f)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + u080f);
        }
        List listOZ7qYn = u080f.oZ7qYn();
        Iterator it2 = listOZ7qYn.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            }
            if (Intrinsics.areEqual(((Reference) it2.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listOZ7qYn.remove(i10);
        this.i2VlO = null;
        if (listOZ7qYn.isEmpty()) {
            u080f.n84TFkA9(System.nanoTime());
            if (this.zYD7SXW6.eLbhX59K(u080f)) {
                return u080f.socket();
            }
        }
        return null;
    }

    public final void eLbhX59K(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!Hq.Lx1jI.aXYSYCVY || Thread.holdsLock(connection)) {
            if (this.i2VlO != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.i2VlO = connection;
            connection.oZ7qYn().add(new AAnYcst(this, this.pz7TsV));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    public final void eTQUrp() {
        if (this.zigsCJW) {
            throw new IllegalStateException("Check failed.");
        }
        this.zigsCJW = true;
        this.fdmP9GD.bsO5Vo();
    }

    @Override // okhttp3.Call
    public void enqueue(Callback responseCallback) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.vskcqLTQ.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        ivfTYNl();
        this.njNibPNp.dispatcher().enqueue$okhttp(new MY3jR(this, responseCallback));
    }

    @Override // okhttp3.Call
    public Response execute() {
        if (!this.vskcqLTQ.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.fdmP9GD.n84TFkA9();
        ivfTYNl();
        try {
            this.njNibPNp.dispatcher().executed$okhttp(this);
            return rtsRj();
        } finally {
            this.njNibPNp.dispatcher().finished$okhttp(this);
        }
    }

    @Override // okhttp3.Call
    public boolean isCanceled() {
        return this.sRtu3PUY;
    }

    @Override // okhttp3.Call
    public boolean isExecuted() {
        return this.vskcqLTQ.get();
    }

    public final void ivfTYNl() {
        this.pz7TsV = okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().zPJpxWz("response.body().close()");
        this.xINpNt2d.callStart(this);
    }

    public final CopyOnWriteArrayList jAM6dcNA() {
        return this.lw3QOa;
    }

    public final boolean mK94T() {
        GU39Hcg gU39Hcg = this.ytgMq;
        if (gU39Hcg == null || !gU39Hcg.uTIfLNK0()) {
            return false;
        }
        HicDZW hicDZW = this.dNE3s;
        Intrinsics.checkNotNull(hicDZW);
        JmXmcSi jmXmcSiAXYSYCVY = hicDZW.aXYSYCVY();
        GU39Hcg gU39Hcg2 = this.ytgMq;
        return jmXmcSiAXYSYCVY.eszJ2B0a(gU39Hcg2 != null ? gU39Hcg2.zPJpxWz() : null);
    }

    public final GU39Hcg mTWLV() {
        return this.ca3iT;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException n84TFkA9(GU39Hcg exchange, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (Intrinsics.areEqual(exchange, this.ytgMq)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.bBHqyf) {
                            if (z10) {
                                this.bBHqyf = false;
                            }
                            if (z11) {
                                this.xnFvJEz = false;
                            }
                            z14 = this.bBHqyf;
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                            }
                            if (!z14) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        } else if (z11 || !this.xnFvJEz) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.bBHqyf = false;
                            }
                            if (z11) {
                                this.xnFvJEz = false;
                            }
                            z14 = this.bBHqyf;
                            if (z14 || this.xnFvJEz) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.xnFvJEz && !this.cOkM2) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            if (z12) {
                this.ytgMq = null;
                U080F u080f = this.i2VlO;
                if (u080f != null) {
                    u080f.uTIfLNK0();
                }
            }
            if (z13) {
                return zDWsfFRp(iOException);
            }
        }
        return iOException;
    }

    public final IOException nyeBEo(IOException iOException) {
        if (this.zigsCJW || !this.fdmP9GD.bsO5Vo()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final void oZ7qYn(boolean z10) {
        GU39Hcg gU39Hcg;
        synchronized (this) {
            if (!this.cOkM2) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z10 && (gU39Hcg = this.ytgMq) != null) {
            gU39Hcg.osx7Pl0E();
        }
        this.ca3iT = null;
    }

    public final void osx7Pl0E(Request request, boolean z10, Mq.GU39Hcg chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (this.ca3iT != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.xnFvJEz) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.bBHqyf) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z10) {
            Gyx10a gyx10a = new Gyx10a(this.njNibPNp.getTaskRunner(), this.zYD7SXW6, this.njNibPNp.readTimeoutMillis(), this.njNibPNp.writeTimeoutMillis(), chain.zDWsfFRp(), chain.osx7Pl0E(), this.njNibPNp.pingIntervalMillis(), this.njNibPNp.retryOnConnectionFailure(), this.njNibPNp.getFastFallback(), this.njNibPNp.address(request.url()), this.njNibPNp.getRouteDatabase(), new Lq.MY3jR(this, this.zYD7SXW6.osx7Pl0E(), chain));
            this.dNE3s = this.njNibPNp.getFastFallback() ? new Lx1jI(gyx10a, this.njNibPNp.getTaskRunner()) : new XR9Xco(gyx10a);
        }
    }

    public final GU39Hcg oyaOvpOs(Mq.GU39Hcg chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        synchronized (this) {
            if (!this.cOkM2) {
                throw new IllegalStateException("released");
            }
            if (this.xnFvJEz) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.bBHqyf) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
        HicDZW hicDZW = this.dNE3s;
        Intrinsics.checkNotNull(hicDZW);
        GU39Hcg gU39Hcg = new GU39Hcg(this, this.xINpNt2d, hicDZW, hicDZW.eszJ2B0a().rJCQt16(this.njNibPNp, chain));
        this.ca3iT = gU39Hcg;
        this.ytgMq = gU39Hcg;
        synchronized (this) {
            this.bBHqyf = true;
            this.xnFvJEz = true;
        }
        if (this.sRtu3PUY) {
            throw new IOException("Canceled");
        }
        return gU39Hcg;
    }

    public final Request rJCQt16() {
        return this.vo5p9AUA;
    }

    @Override // okhttp3.Call
    public Request request() {
        return this.vo5p9AUA;
    }

    public final OkHttpClient rjljd6i() {
        return this.njNibPNp;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009e  */
    public final Response rtsRj() {
        ArrayList arrayList = new ArrayList();
        CollectionsKt.addAll(arrayList, this.njNibPNp.interceptors());
        arrayList.add(new Mq.Lx1jI(this.njNibPNp));
        arrayList.add(new Mq.MY3jR(this.njNibPNp.cookieJar()));
        arrayList.add(new Jq.MY3jR(this.njNibPNp.cache()));
        arrayList.add(Lq.AAnYcst.eszJ2B0a);
        if (!this.gmzPK) {
            CollectionsKt.addAll(arrayList, this.njNibPNp.networkInterceptors());
        }
        arrayList.add(new Mq.AAnYcst(this.gmzPK));
        boolean z10 = false;
        try {
            try {
                Response responseProceed = new Mq.GU39Hcg(this, arrayList, 0, null, this.vo5p9AUA, this.njNibPNp.connectTimeoutMillis(), this.njNibPNp.readTimeoutMillis(), this.njNibPNp.writeTimeoutMillis()).proceed(this.vo5p9AUA);
                if (isCanceled()) {
                    Hq.GU39Hcg.osx7Pl0E(responseProceed);
                    throw new IOException("Canceled");
                }
                sMxPLer(null);
                return responseProceed;
            } catch (IOException e10) {
                z10 = true;
                IOException iOExceptionSMxPLer = sMxPLer(e10);
                Intrinsics.checkNotNull(iOExceptionSMxPLer, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionSMxPLer;
            }
        } catch (Throwable th2) {
            if (!z10) {
                sMxPLer(null);
            }
            throw th2;
        }
        if (!z10) {
            sMxPLer(null);
        }
        throw th2;
    }

    public final IOException sMxPLer(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.cOkM2) {
                    this.cOkM2 = false;
                    if (!this.bBHqyf && !this.xnFvJEz) {
                        z10 = true;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10 ? zDWsfFRp(iOException) : iOException;
    }

    @Override // okhttp3.Call
    public ECK8f timeout() {
        return this.fdmP9GD;
    }

    public final EventListener uTIfLNK0() {
        return this.xINpNt2d;
    }

    public final boolean uYRSwDm() {
        return this.gmzPK;
    }

    public final String wtGiK9b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(isCanceled() ? "canceled " : "");
        sb2.append(this.gmzPK ? "web socket" : p497q7.SFMiYa.CST_CTA_CALL_ACTION);
        sb2.append(" to ");
        sb2.append(c1pvtY());
        return sb2.toString();
    }

    public final IOException zDWsfFRp(IOException iOException) {
        Socket socketEImdmIyv;
        boolean z10 = Hq.Lx1jI.aXYSYCVY;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        U080F u080f = this.i2VlO;
        if (u080f != null) {
            if (z10 && Thread.holdsLock(u080f)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + u080f);
            }
            synchronized (u080f) {
                socketEImdmIyv = eImdmIyv();
            }
            if (this.i2VlO == null) {
                if (socketEImdmIyv != null) {
                    Hq.Lx1jI.rjljd6i(socketEImdmIyv);
                }
                this.xINpNt2d.connectionReleased(this, u080f);
                u080f.rjljd6i().dUI84(u080f, this);
                if (socketEImdmIyv != null) {
                    u080f.rjljd6i().osx7Pl0E(u080f);
                }
            } else if (socketEImdmIyv != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionNyeBEo = nyeBEo(iOException);
        if (iOException == null) {
            this.xINpNt2d.callEnd(this);
            return iOExceptionNyeBEo;
        }
        EventListener eventListener = this.xINpNt2d;
        Intrinsics.checkNotNull(iOExceptionNyeBEo);
        eventListener.callFailed(this, iOExceptionNyeBEo);
        return iOExceptionNyeBEo;
    }

    public final U080F zPJpxWz() {
        return this.i2VlO;
    }

    @Override // okhttp3.Call
    public Call clone() {
        return new SFMiYa(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }
}
