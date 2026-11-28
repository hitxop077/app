package Oq;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.InstantKt;
import okhttp3.Headers;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F implements Closeable, AutoCloseable {
    public static final AAnYcst hPPIn = new AAnYcst(null);
    public static final RkdvoZ tEbMphw;
    public long aunfN;
    public long bBHqyf;
    public final Socket c7YX1WU9;
    public long cOkM2;
    public final LksRT6 ca3iT;
    public final Kq.RFQ3AA8 dNE3s;
    public final Set egwiL;
    public int fdmP9GD;
    public final Map gmzPK;
    public final Pq.MY3jR gzG2nSGx;
    public final Kq.RFQ3AA8 i2VlO;
    public final LNd998w jac3rpKK;
    public final RkdvoZ kEFka3;
    public long lw3QOa;
    public long lxTJQA;
    public RkdvoZ nhkrxQ;
    public final boolean njNibPNp;
    public final Kq.LNd998w pz7TsV;
    public final Oq.RFQ3AA8 qLTwSRg;
    public long sRtu3PUY;
    public final XR9Xco unpHX;
    public final RFQ3AA8 vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public long xnFvJEz;
    public long ytgMq;
    public final String zYD7SXW6;
    public final Kq.RFQ3AA8 zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RkdvoZ eszJ2B0a() {
            return U080F.tEbMphw;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Kq.LNd998w aXYSYCVY;
        public RFQ3AA8 dUI84;
        public Socket eLbhX59K;
        public boolean eszJ2B0a;
        public p090cr.W7Cnq5 ivfTYNl;
        public LksRT6 oZ7qYn;
        public p090cr.XbU7b osx7Pl0E;
        public int rjljd6i;
        public String zDWsfFRp;
        public Oq.RFQ3AA8 zPJpxWz;

        public MY3jR(boolean z10, Kq.LNd998w taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = taskRunner;
            this.dUI84 = RFQ3AA8.aXYSYCVY;
            this.oZ7qYn = LksRT6.aXYSYCVY;
            this.zPJpxWz = Oq.RFQ3AA8.MY3jR.eszJ2B0a;
        }

        public final MY3jR aXYSYCVY(Oq.RFQ3AA8 flowControlListener) {
            Intrinsics.checkNotNullParameter(flowControlListener, "flowControlListener");
            this.zPJpxWz = flowControlListener;
            return this;
        }

        public final int dUI84() {
            return this.rjljd6i;
        }

        public final boolean eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final U080F eszJ2B0a() {
            return new U080F(this);
        }

        public final Oq.RFQ3AA8 ivfTYNl() {
            return this.zPJpxWz;
        }

        public final void jAM6dcNA(p090cr.W7Cnq5 w7Cnq5) {
            Intrinsics.checkNotNullParameter(w7Cnq5, "<set-?>");
            this.ivfTYNl = w7Cnq5;
        }

        public final void mTWLV(p090cr.XbU7b xbU7b) {
            Intrinsics.checkNotNullParameter(xbU7b, "<set-?>");
            this.osx7Pl0E = xbU7b;
        }

        public final LksRT6 oZ7qYn() {
            return this.oZ7qYn;
        }

        public final RFQ3AA8 osx7Pl0E() {
            return this.dUI84;
        }

        public final Kq.LNd998w q1ORKN() {
            return this.aXYSYCVY;
        }

        public final p090cr.W7Cnq5 qLLw0g() {
            p090cr.W7Cnq5 w7Cnq5 = this.ivfTYNl;
            if (w7Cnq5 != null) {
                return w7Cnq5;
            }
            Intrinsics.throwUninitializedPropertyAccessException("source");
            return null;
        }

        public final void rJCQt16(Socket socket) {
            Intrinsics.checkNotNullParameter(socket, "<set-?>");
            this.eLbhX59K = socket;
        }

        public final p090cr.XbU7b rjljd6i() {
            p090cr.XbU7b xbU7b = this.osx7Pl0E;
            if (xbU7b != null) {
                return xbU7b;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sink");
            return null;
        }

        public final MY3jR rtsRj(Socket socket, String peerName, p090cr.W7Cnq5 source, p090cr.XbU7b sink) {
            String str;
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            rJCQt16(socket);
            if (this.eszJ2B0a) {
                str = Hq.Lx1jI.eLbhX59K + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            yxejkub(str);
            jAM6dcNA(source);
            mTWLV(sink);
            return this;
        }

        public final MY3jR uTIfLNK0(RFQ3AA8 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.dUI84 = listener;
            return this;
        }

        public final MY3jR uYRSwDm(int i10) {
            this.rjljd6i = i10;
            return this;
        }

        public final void yxejkub(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.zDWsfFRp = str;
        }

        public final String zDWsfFRp() {
            String str = this.zDWsfFRp;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            return null;
        }

        public final Socket zPJpxWz() {
            Socket socket = this.eLbhX59K;
            if (socket != null) {
                return socket;
            }
            Intrinsics.throwUninitializedPropertyAccessException("socket");
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public static final AAnYcst eszJ2B0a = new AAnYcst(null);
        public static final RFQ3AA8 aXYSYCVY = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
            public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AAnYcst() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            @Override // Oq.U080F.RFQ3AA8
            public void aXYSYCVY(Jg4Z0Io9 stream) {
                Intrinsics.checkNotNullParameter(stream, "stream");
                stream.ivfTYNl(Oq.AAnYcst.REFUSED_STREAM, null);
            }
        }

        public abstract void aXYSYCVY(Jg4Z0Io9 jg4Z0Io9);

        public void eszJ2B0a(U080F connection, RkdvoZ settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }
    }

    static {
        RkdvoZ rkdvoZ = new RkdvoZ();
        rkdvoZ.oZ7qYn(4, 65535);
        rkdvoZ.oZ7qYn(5, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        tEbMphw = rkdvoZ;
    }

    public U080F(MY3jR builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean zELbhX59K = builder.eLbhX59K();
        this.njNibPNp = zELbhX59K;
        this.vo5p9AUA = builder.osx7Pl0E();
        this.gmzPK = new LinkedHashMap();
        String strZDWsfFRp = builder.zDWsfFRp();
        this.zYD7SXW6 = strZDWsfFRp;
        this.fdmP9GD = builder.eLbhX59K() ? 3 : 2;
        Kq.LNd998w lNd998wQ1ORKN = builder.q1ORKN();
        this.pz7TsV = lNd998wQ1ORKN;
        Kq.RFQ3AA8 rfq3aa8QLLw0g = lNd998wQ1ORKN.qLLw0g();
        this.dNE3s = rfq3aa8QLLw0g;
        this.i2VlO = lNd998wQ1ORKN.qLLw0g();
        this.zigsCJW = lNd998wQ1ORKN.qLLw0g();
        this.ca3iT = builder.oZ7qYn();
        this.qLTwSRg = builder.ivfTYNl();
        RkdvoZ rkdvoZ = new RkdvoZ();
        if (builder.eLbhX59K()) {
            rkdvoZ.oZ7qYn(4, 16777216);
        }
        this.kEFka3 = rkdvoZ;
        this.nhkrxQ = tEbMphw;
        this.gzG2nSGx = new Pq.MY3jR(0);
        this.lxTJQA = this.nhkrxQ.eLbhX59K();
        this.c7YX1WU9 = builder.zPJpxWz();
        this.unpHX = new XR9Xco(builder.rjljd6i(), zELbhX59K);
        this.jac3rpKK = new LNd998w(this, new JmXmcSi(builder.qLLw0g(), zELbhX59K));
        this.egwiL = new LinkedHashSet();
        if (builder.dUI84() != 0) {
            final long nanos = TimeUnit.MILLISECONDS.toNanos(builder.dUI84());
            rfq3aa8QLLw0g.q1ORKN(strZDWsfFRp + " ping", nanos, new Function0() { // from class: Oq.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(U080F.q1ORKN(this.njNibPNp, nanos));
                }
            });
        }
    }

    public static final Unit g6RGH0(U080F u080f, int i10, Oq.AAnYcst aAnYcst) {
        u080f.ca3iT.zDWsfFRp(i10, aAnYcst);
        synchronized (u080f) {
            u080f.egwiL.remove(Integer.valueOf(i10));
        }
        return Unit.INSTANCE;
    }

    public static final Unit hFmLjv(U080F u080f, int i10, List list) {
        if (u080f.ca3iT.aXYSYCVY(i10, list)) {
            try {
                u080f.unpHX.uYRSwDm(i10, Oq.AAnYcst.CANCEL);
                synchronized (u080f) {
                    u080f.egwiL.remove(Integer.valueOf(i10));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (IOException unused) {
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void jAMNa31d(U080F u080f, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        u080f.owktvLvb(z10);
    }

    public static final Unit lRish(U080F u080f, int i10, long j10) {
        try {
            u080f.unpHX.rJCQt16(i10, j10);
        } catch (IOException e10) {
            u080f.f4bPf(e10);
        }
        return Unit.INSTANCE;
    }

    public static final long q1ORKN(U080F u080f, long j10) {
        boolean z10;
        synchronized (u080f) {
            long j11 = u080f.xnFvJEz;
            long j12 = u080f.bBHqyf;
            if (j11 < j12) {
                z10 = true;
            } else {
                u080f.bBHqyf = j12 + 1;
                z10 = false;
            }
        }
        if (z10) {
            u080f.f4bPf(null);
            return -1L;
        }
        u080f.znIff(false, 1, 0);
        return j10;
    }

    public static final Unit rD35B(U080F u080f, int i10, p090cr.N1vNRFSd n1vNRFSd, int i11, boolean z10) {
        try {
            boolean zEszJ2B0a = u080f.ca3iT.eszJ2B0a(i10, n1vNRFSd, i11, z10);
            if (zEszJ2B0a) {
                u080f.unpHX.uYRSwDm(i10, Oq.AAnYcst.CANCEL);
            }
            if (zEszJ2B0a || z10) {
                synchronized (u080f) {
                    u080f.egwiL.remove(Integer.valueOf(i10));
                    Unit unit = Unit.INSTANCE;
                }
            }
        } catch (IOException unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 A[Catch: IOException -> 0x0024, TRY_LEAVE, TryCatch #1 {IOException -> 0x0024, blocks: (B:4:0x0008, B:7:0x0013, B:9:0x001f, B:12:0x0022, B:13:0x0023, B:8:0x0014), top: B:19:0x0008, inners: #0 }] */
    public static final Unit tV9jQB5(U080F u080f, int i10, List list, boolean z10) {
        boolean zELbhX59K = u080f.ca3iT.eLbhX59K(i10, list, z10);
        if (zELbhX59K) {
            try {
                u080f.unpHX.uYRSwDm(i10, Oq.AAnYcst.CANCEL);
                if (zELbhX59K || z10) {
                    synchronized (u080f) {
                        u080f.egwiL.remove(Integer.valueOf(i10));
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } catch (IOException unused) {
            }
        } else if (zELbhX59K) {
            synchronized (u080f) {
                u080f.egwiL.remove(Integer.valueOf(i10));
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            synchronized (u080f) {
                u080f.egwiL.remove(Integer.valueOf(i10));
                Unit unit3 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit xtDvlagA(U080F u080f) {
        u080f.znIff(false, 2, 0);
        return Unit.INSTANCE;
    }

    public static final Unit zY0gbzI(U080F u080f, int i10, Oq.AAnYcst aAnYcst) {
        try {
            u080f.kHUok5hr(i10, aAnYcst);
        } catch (IOException e10) {
            u080f.f4bPf(e10);
        }
        return Unit.INSTANCE;
    }

    public final boolean aB0u11(long j10) {
        synchronized (this) {
            if (this.vskcqLTQ) {
                return false;
            }
            return this.sRtu3PUY >= this.cOkM2 || j10 < this.lw3QOa;
        }
    }

    public final Jg4Z0Io9 ajI4U(int i10) {
        Jg4Z0Io9 jg4Z0Io9;
        synchronized (this) {
            jg4Z0Io9 = (Jg4Z0Io9) this.gmzPK.get(Integer.valueOf(i10));
        }
        return jg4Z0Io9;
    }

    public final void bYzRfh(final int i10, final Oq.AAnYcst errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Kq.RFQ3AA8.zDWsfFRp(this.i2VlO, this.zYD7SXW6 + '[' + i10 + "] onReset", 0L, false, new Function0() { // from class: Oq.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.g6RGH0(this.njNibPNp, i10, errorCode);
            }
        }, 6, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        egsKh(Oq.AAnYcst.NO_ERROR, Oq.AAnYcst.CANCEL, null);
    }

    public final RkdvoZ cn2fu() {
        return this.kEFka3;
    }

    public final void dQccS3(final int i10, final long j10) {
        Kq.RFQ3AA8.zDWsfFRp(this.dNE3s, this.zYD7SXW6 + '[' + i10 + "] windowUpdate", 0L, false, new Function0() { // from class: Oq.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.lRish(this.njNibPNp, i10, j10);
            }
        }, 6, null);
    }

    public final void dSqtT(Oq.AAnYcst statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.unpHX) {
            Ref.IntRef intRef = new Ref.IntRef();
            synchronized (this) {
                if (this.vskcqLTQ) {
                    return;
                }
                this.vskcqLTQ = true;
                int i10 = this.xINpNt2d;
                intRef.element = i10;
                Unit unit = Unit.INSTANCE;
                this.unpHX.rjljd6i(i10, statusCode, Hq.GU39Hcg.eszJ2B0a);
            }
        }
    }

    public final Jg4Z0Io9 e0iijGfH(int i10) {
        Jg4Z0Io9 jg4Z0Io9;
        synchronized (this) {
            jg4Z0Io9 = (Jg4Z0Io9) this.gmzPK.remove(Integer.valueOf(i10));
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
        return jg4Z0Io9;
    }

    public final void egsKh(Oq.AAnYcst connectionCode, Oq.AAnYcst streamCode, IOException iOException) {
        int i10;
        Object[] array;
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
        if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            dSqtT(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.gmzPK.isEmpty()) {
                    array = null;
                } else {
                    array = this.gmzPK.values().toArray(new Jg4Z0Io9[0]);
                    this.gmzPK.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Jg4Z0Io9[] jg4Z0Io9Arr = (Jg4Z0Io9[]) array;
        if (jg4Z0Io9Arr != null) {
            for (Jg4Z0Io9 jg4Z0Io9 : jg4Z0Io9Arr) {
                try {
                    jg4Z0Io9.ivfTYNl(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.unpHX.close();
        } catch (IOException unused3) {
        }
        try {
            this.c7YX1WU9.close();
        } catch (IOException unused4) {
        }
        this.dNE3s.rJCQt16();
        this.i2VlO.rJCQt16();
        this.zigsCJW.rJCQt16();
    }

    public final void f4bPf(IOException iOException) {
        Oq.AAnYcst aAnYcst = Oq.AAnYcst.PROTOCOL_ERROR;
        egsKh(aAnYcst, aAnYcst, iOException);
    }

    public final boolean fDw2PHn(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final boolean fIz14cTt() {
        return this.njNibPNp;
    }

    public final void flush() {
        this.unpHX.flush();
    }

    public final Oq.RFQ3AA8 gOqrBax() {
        return this.qLTwSRg;
    }

    public final int gbFHS2() {
        return this.fdmP9GD;
    }

    public final Map iQPti() {
        return this.gmzPK;
    }

    public final void jQ1un5PA(final int i10, final List requestHeaders) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        synchronized (this) {
            if (this.egwiL.contains(Integer.valueOf(i10))) {
                xaBTL6e(i10, Oq.AAnYcst.PROTOCOL_ERROR);
                return;
            }
            this.egwiL.add(Integer.valueOf(i10));
            Kq.RFQ3AA8.zDWsfFRp(this.i2VlO, this.zYD7SXW6 + '[' + i10 + "] onRequest", 0L, false, new Function0() { // from class: Oq.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return U080F.hFmLjv(this.njNibPNp, i10, requestHeaders);
                }
            }, 6, null);
        }
    }

    public final long k1RnCK1W() {
        return this.lxTJQA;
    }

    public final void k3b39g5() {
        synchronized (this) {
            long j10 = this.sRtu3PUY;
            long j11 = this.cOkM2;
            if (j10 < j11) {
                return;
            }
            this.cOkM2 = j11 + 1;
            this.lw3QOa = System.nanoTime() + ((long) InstantKt.NANOS_PER_SECOND);
            Unit unit = Unit.INSTANCE;
            Kq.RFQ3AA8.zDWsfFRp(this.dNE3s, this.zYD7SXW6 + " ping", 0L, false, new Function0() { // from class: Oq.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return U080F.xtDvlagA(this.njNibPNp);
                }
            }, 6, null);
        }
    }

    public final void kHUok5hr(int i10, Oq.AAnYcst statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        this.unpHX.uYRSwDm(i10, statusCode);
    }

    public final Jg4Z0Io9 nZaGFW(int i10, List list, boolean z10) throws Throwable {
        Throwable th2;
        boolean z11 = true;
        boolean z12 = !z10;
        synchronized (this.unpHX) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.fdmP9GD > 1073741823) {
                                try {
                                    dSqtT(Oq.AAnYcst.REFUSED_STREAM);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                }
                            }
                            try {
                                if (this.vskcqLTQ) {
                                    throw new Oq.MY3jR();
                                }
                                int i11 = this.fdmP9GD;
                                this.fdmP9GD = i11 + 2;
                                Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(i11, this, z12, false, null);
                                if (z10 && this.aunfN < this.lxTJQA && jg4Z0Io9.jAM6dcNA() < jg4Z0Io9.rJCQt16()) {
                                    z11 = false;
                                }
                                if (jg4Z0Io9.n84TFkA9()) {
                                    this.gmzPK.put(Integer.valueOf(i11), jg4Z0Io9);
                                }
                                Unit unit = Unit.INSTANCE;
                                if (i10 == 0) {
                                    this.unpHX.zPJpxWz(z12, i11, list);
                                } else {
                                    if (this.njNibPNp) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.unpHX.uTIfLNK0(i10, i11, list);
                                }
                                if (z11) {
                                    this.unpHX.flush();
                                }
                                return jg4Z0Io9;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    public final void owktvLvb(boolean z10) {
        if (z10) {
            this.unpHX.ivfTYNl();
            this.unpHX.yxejkub(this.kEFka3);
            int iELbhX59K = this.kEFka3.eLbhX59K();
            if (iELbhX59K != 65535) {
                this.unpHX.rJCQt16(0, iELbhX59K - 65535);
            }
        }
        Kq.RFQ3AA8.zDWsfFRp(this.pz7TsV.qLLw0g(), this.zYD7SXW6, 0L, false, this.jac3rpKK, 6, null);
    }

    public final XR9Xco pIeOLUO0() {
        return this.unpHX;
    }

    public final void pRC4y(long j10) {
        synchronized (this) {
            try {
                Pq.MY3jR.eLbhX59K(this.gzG2nSGx, j10, 0L, 2, null);
                long jEszJ2B0a = this.gzG2nSGx.eszJ2B0a();
                if (jEszJ2B0a >= this.kEFka3.eLbhX59K() / 2) {
                    dQccS3(0, jEszJ2B0a);
                    Pq.MY3jR.eLbhX59K(this.gzG2nSGx, 0L, jEszJ2B0a, 1, null);
                }
                this.qLTwSRg.eszJ2B0a(this.gzG2nSGx);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void pwNLHN6(final int i10, p090cr.W7Cnq5 source, final int i11, final boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        final p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        long j10 = i11;
        source.ceTXybVl(j10);
        source.read(n1vNRFSd, j10);
        Kq.RFQ3AA8.zDWsfFRp(this.i2VlO, this.zYD7SXW6 + '[' + i10 + "] onData", 0L, false, new Function0() { // from class: Oq.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.rD35B(this.njNibPNp, i10, n1vNRFSd, i11, z10);
            }
        }, 6, null);
    }

    public final RkdvoZ qCP0O() {
        return this.nhkrxQ;
    }

    public final void r1Qlf(int i10) {
        this.xINpNt2d = i10;
    }

    public final Jg4Z0Io9 r5PETn(List requestHeaders, boolean z10) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        return nZaGFW(0, requestHeaders, z10);
    }

    public final String rrOpSI() {
        return this.zYD7SXW6;
    }

    public final void sxIF4R1(final int i10, final List requestHeaders, final boolean z10) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        Kq.RFQ3AA8.zDWsfFRp(this.i2VlO, this.zYD7SXW6 + '[' + i10 + "] onHeaders", 0L, false, new Function0() { // from class: Oq.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.tV9jQB5(this.njNibPNp, i10, requestHeaders, z10);
            }
        }, 6, null);
    }

    public final void t6NhO2(int i10, boolean z10, List alternating) {
        Intrinsics.checkNotNullParameter(alternating, "alternating");
        this.unpHX.zPJpxWz(z10, i10, alternating);
    }

    public final void tF6en9aP(RkdvoZ rkdvoZ) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<set-?>");
        this.nhkrxQ = rkdvoZ;
    }

    public final void vY04b(int i10, boolean z10, p090cr.N1vNRFSd n1vNRFSd, long j10) {
        long j11;
        long j12;
        int iMin;
        long j13;
        if (j10 == 0) {
            this.unpHX.osx7Pl0E(z10, i10, n1vNRFSd, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j11 = this.aunfN;
                            j12 = this.lxTJQA;
                            if (j11 >= j12) {
                                if (!this.gmzPK.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                iMin = Math.min((int) Math.min(j10, j12 - j11), this.unpHX.qLLw0g());
                j13 = iMin;
                this.aunfN += j13;
                Unit unit = Unit.INSTANCE;
            }
            j10 -= j13;
            this.unpHX.osx7Pl0E(z10 && j10 == 0, i10, n1vNRFSd, iMin);
        }
    }

    public final int wZvYQ() {
        return this.xINpNt2d;
    }

    public final void xaBTL6e(final int i10, final Oq.AAnYcst errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Kq.RFQ3AA8.zDWsfFRp(this.dNE3s, this.zYD7SXW6 + '[' + i10 + "] writeSynReset", 0L, false, new Function0() { // from class: Oq.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.zY0gbzI(this.njNibPNp, i10, errorCode);
            }
        }, 6, null);
    }

    public final RFQ3AA8 zlPyDfl() {
        return this.vo5p9AUA;
    }

    public final void znIff(boolean z10, int i10, int i11) {
        try {
            this.unpHX.q1ORKN(z10, i10, i11);
        } catch (IOException e10) {
            f4bPf(e10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements JmXmcSi.RFQ3AA8, Function0 {
        public final JmXmcSi njNibPNp;
        public final /* synthetic */ U080F vo5p9AUA;

        public LNd998w(U080F u080f, JmXmcSi reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.vo5p9AUA = u080f;
            this.njNibPNp = reader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit mTWLV(U080F u080f, Ref.ObjectRef objectRef) {
            u080f.zlPyDfl().eszJ2B0a(u080f, (RkdvoZ) objectRef.element);
            return Unit.INSTANCE;
        }

        public static final Unit oyaOvpOs(LNd998w lNd998w, boolean z10, RkdvoZ rkdvoZ) {
            lNd998w.yxejkub(z10, rkdvoZ);
            return Unit.INSTANCE;
        }

        public static final Unit rJCQt16(U080F u080f, Jg4Z0Io9 jg4Z0Io9) {
            try {
                u080f.zlPyDfl().aXYSYCVY(jg4Z0Io9);
            } catch (IOException e10) {
                okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().q1ORKN("Http2Connection.Listener failure for " + u080f.rrOpSI(), 4, e10);
                try {
                    jg4Z0Io9.ivfTYNl(Oq.AAnYcst.PROTOCOL_ERROR, e10);
                } catch (IOException unused) {
                }
            }
            return Unit.INSTANCE;
        }

        public static final Unit rtsRj(U080F u080f, int i10, int i11) {
            u080f.znIff(true, i10, i11);
            return Unit.INSTANCE;
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void aXYSYCVY(int i10, int i11, List requestHeaders) {
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            this.vo5p9AUA.jQ1un5PA(i11, requestHeaders);
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void dUI84(int i10, Oq.AAnYcst errorCode, p090cr.GU39Hcg debugData) {
            int i11;
            Object[] array;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            debugData.size();
            U080F u080f = this.vo5p9AUA;
            synchronized (u080f) {
                array = u080f.iQPti().values().toArray(new Jg4Z0Io9[0]);
                u080f.vskcqLTQ = true;
                Unit unit = Unit.INSTANCE;
            }
            for (Jg4Z0Io9 jg4Z0Io9 : (Jg4Z0Io9[]) array) {
                if (jg4Z0Io9.q1ORKN() > i10 && jg4Z0Io9.oyaOvpOs()) {
                    jg4Z0Io9.mK94T(Oq.AAnYcst.REFUSED_STREAM);
                    this.vo5p9AUA.e0iijGfH(jg4Z0Io9.q1ORKN());
                }
            }
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void eLbhX59K(boolean z10, final int i10, final int i11) {
            if (!z10) {
                Kq.RFQ3AA8 rfq3aa8 = this.vo5p9AUA.dNE3s;
                String str = this.vo5p9AUA.rrOpSI() + " ping";
                final U080F u080f = this.vo5p9AUA;
                Kq.RFQ3AA8.zDWsfFRp(rfq3aa8, str, 0L, false, new Function0() { // from class: Oq.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return U080F.LNd998w.rtsRj(u080f, i10, i11);
                    }
                }, 6, null);
                return;
            }
            U080F u080f2 = this.vo5p9AUA;
            synchronized (u080f2) {
                try {
                    if (i10 == 1) {
                        u080f2.xnFvJEz++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            u080f2.ytgMq++;
                            Intrinsics.checkNotNull(u080f2, "null cannot be cast to non-null type java.lang.Object");
                            u080f2.notifyAll();
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        u080f2.sRtu3PUY++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void eszJ2B0a(boolean z10, int i10, p090cr.W7Cnq5 source, int i11) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.vo5p9AUA.fDw2PHn(i10)) {
                this.vo5p9AUA.pwNLHN6(i10, source, i11, z10);
                return;
            }
            Jg4Z0Io9 jg4Z0Io9AjI4U = this.vo5p9AUA.ajI4U(i10);
            if (jg4Z0Io9AjI4U == null) {
                this.vo5p9AUA.xaBTL6e(i10, Oq.AAnYcst.PROTOCOL_ERROR);
                long j10 = i11;
                this.vo5p9AUA.pRC4y(j10);
                source.skip(j10);
                return;
            }
            jg4Z0Io9AjI4U.c1pvtY(source, i11);
            if (z10) {
                jg4Z0Io9AjI4U.eImdmIyv(Headers.EMPTY, true);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            jAM6dcNA();
            return Unit.INSTANCE;
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void ivfTYNl(boolean z10, int i10, int i11, List headerBlock) {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.vo5p9AUA.fDw2PHn(i10)) {
                this.vo5p9AUA.sxIF4R1(i10, headerBlock, z10);
                return;
            }
            final U080F u080f = this.vo5p9AUA;
            synchronized (u080f) {
                Jg4Z0Io9 jg4Z0Io9AjI4U = u080f.ajI4U(i10);
                if (jg4Z0Io9AjI4U != null) {
                    Unit unit = Unit.INSTANCE;
                    jg4Z0Io9AjI4U.eImdmIyv(Hq.Lx1jI.bsO5Vo(headerBlock), z10);
                    return;
                }
                if (u080f.vskcqLTQ) {
                    return;
                }
                if (i10 <= u080f.wZvYQ()) {
                    return;
                }
                if (i10 % 2 == u080f.gbFHS2() % 2) {
                    return;
                }
                final Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(i10, u080f, false, z10, Hq.Lx1jI.bsO5Vo(headerBlock));
                u080f.r1Qlf(i10);
                u080f.iQPti().put(Integer.valueOf(i10), jg4Z0Io9);
                Kq.RFQ3AA8.zDWsfFRp(u080f.pz7TsV.qLLw0g(), u080f.rrOpSI() + '[' + i10 + "] onStream", 0L, false, new Function0() { // from class: Oq.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return U080F.LNd998w.rJCQt16(u080f, jg4Z0Io9);
                    }
                }, 6, null);
            }
        }

        public void jAM6dcNA() throws Throwable {
            Oq.AAnYcst aAnYcst = Oq.AAnYcst.INTERNAL_ERROR;
            try {
                try {
                    this.njNibPNp.osx7Pl0E(this);
                    while (this.njNibPNp.ivfTYNl(false, this)) {
                    }
                    try {
                        this.vo5p9AUA.egsKh(Oq.AAnYcst.NO_ERROR, Oq.AAnYcst.CANCEL, null);
                        Hq.GU39Hcg.osx7Pl0E(this.njNibPNp);
                    } catch (IOException e10) {
                        e = e10;
                        Oq.AAnYcst aAnYcst2 = Oq.AAnYcst.PROTOCOL_ERROR;
                        this.vo5p9AUA.egsKh(aAnYcst2, aAnYcst2, e);
                        Hq.GU39Hcg.osx7Pl0E(this.njNibPNp);
                    }
                } catch (IOException e11) {
                    e = e11;
                } catch (Throwable th2) {
                    th = th2;
                    this.vo5p9AUA.egsKh(aAnYcst, aAnYcst, null);
                    Hq.GU39Hcg.osx7Pl0E(this.njNibPNp);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                this.vo5p9AUA.egsKh(aAnYcst, aAnYcst, null);
                Hq.GU39Hcg.osx7Pl0E(this.njNibPNp);
                throw th;
            }
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void osx7Pl0E(int i10, long j10) {
            if (i10 == 0) {
                U080F u080f = this.vo5p9AUA;
                synchronized (u080f) {
                    u080f.lxTJQA = u080f.k1RnCK1W() + j10;
                    Intrinsics.checkNotNull(u080f, "null cannot be cast to non-null type java.lang.Object");
                    u080f.notifyAll();
                    Unit unit = Unit.INSTANCE;
                }
                return;
            }
            Jg4Z0Io9 jg4Z0Io9AjI4U = this.vo5p9AUA.ajI4U(i10);
            if (jg4Z0Io9AjI4U != null) {
                synchronized (jg4Z0Io9AjI4U) {
                    jg4Z0Io9AjI4U.aXYSYCVY(j10);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void rjljd6i(int i10, Oq.AAnYcst errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            if (this.vo5p9AUA.fDw2PHn(i10)) {
                this.vo5p9AUA.bYzRfh(i10, errorCode);
                return;
            }
            Jg4Z0Io9 jg4Z0Io9E0iijGfH = this.vo5p9AUA.e0iijGfH(i10);
            if (jg4Z0Io9E0iijGfH != null) {
                jg4Z0Io9E0iijGfH.mK94T(errorCode);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [Oq.RkdvoZ, T] */
        public final void yxejkub(boolean z10, RkdvoZ rkdvoZ) {
            ?? r10;
            long jELbhX59K;
            int i10;
            Jg4Z0Io9[] jg4Z0Io9Arr;
            RkdvoZ settings = rkdvoZ;
            Intrinsics.checkNotNullParameter(settings, "settings");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            XR9Xco xR9XcoPIeOLUO0 = this.vo5p9AUA.pIeOLUO0();
            final U080F u080f = this.vo5p9AUA;
            synchronized (xR9XcoPIeOLUO0) {
                synchronized (u080f) {
                    try {
                        RkdvoZ rkdvoZQCP0O = u080f.qCP0O();
                        if (z10) {
                            r10 = settings;
                        } else {
                            RkdvoZ rkdvoZ2 = new RkdvoZ();
                            rkdvoZ2.dUI84(rkdvoZQCP0O);
                            rkdvoZ2.dUI84(settings);
                            r10 = rkdvoZ2;
                        }
                        objectRef.element = r10;
                        jELbhX59K = ((long) r10.eLbhX59K()) - ((long) rkdvoZQCP0O.eLbhX59K());
                        jg4Z0Io9Arr = (jELbhX59K == 0 || u080f.iQPti().isEmpty()) ? null : (Jg4Z0Io9[]) u080f.iQPti().values().toArray(new Jg4Z0Io9[0]);
                        u080f.tF6en9aP((RkdvoZ) objectRef.element);
                        Kq.RFQ3AA8.zDWsfFRp(u080f.zigsCJW, u080f.rrOpSI() + " onSettings", 0L, false, new Function0() { // from class: Oq.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.LNd998w.mTWLV(u080f, objectRef);
                            }
                        }, 6, null);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    u080f.pIeOLUO0().eszJ2B0a((RkdvoZ) objectRef.element);
                } catch (IOException e10) {
                    u080f.f4bPf(e10);
                }
                Unit unit2 = Unit.INSTANCE;
            }
            if (jg4Z0Io9Arr != null) {
                for (Jg4Z0Io9 jg4Z0Io9 : jg4Z0Io9Arr) {
                    synchronized (jg4Z0Io9) {
                        jg4Z0Io9.aXYSYCVY(jELbhX59K);
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
            }
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void zDWsfFRp(final boolean z10, final RkdvoZ settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Kq.RFQ3AA8.zDWsfFRp(this.vo5p9AUA.dNE3s, this.vo5p9AUA.rrOpSI() + " applyAndAckSettings", 0L, false, new Function0() { // from class: Oq.NUIvmoc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return U080F.LNd998w.oyaOvpOs(this.njNibPNp, z10, settings);
                }
            }, 6, null);
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void oZ7qYn() {
        }

        @Override // Oq.JmXmcSi.RFQ3AA8
        public void zPJpxWz(int i10, int i11, int i12, boolean z10) {
        }
    }
}
