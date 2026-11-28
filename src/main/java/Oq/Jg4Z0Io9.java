package Oq;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import p090cr.ECK8f;
import p090cr.FsJiNjAN;
import p090cr.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public static final MY3jR uYRSwDm = new MY3jR(null);
    public final U080F aXYSYCVY;
    public boolean dUI84;
    public final Pq.MY3jR eLbhX59K;
    public final int eszJ2B0a;
    public long ivfTYNl;
    public final RFQ3AA8 oZ7qYn;
    public final ArrayDeque osx7Pl0E;
    public Oq.AAnYcst q1ORKN;
    public final LNd998w qLLw0g;
    public final AAnYcst rjljd6i;
    public IOException uTIfLNK0;
    public long zDWsfFRp;
    public final LNd998w zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements FsJiNjAN {
        public Headers gmzPK;
        public boolean njNibPNp;
        public final p090cr.N1vNRFSd vo5p9AUA = new p090cr.N1vNRFSd();
        public boolean zYD7SXW6;

        public AAnYcst(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(jg4Z0Io9)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jg4Z0Io9);
            }
            Jg4Z0Io9 jg4Z0Io10 = Jg4Z0Io9.this;
            synchronized (jg4Z0Io10) {
                if (this.zYD7SXW6) {
                    return;
                }
                boolean z10 = jg4Z0Io10.zPJpxWz() == null;
                Unit unit = Unit.INSTANCE;
                if (!Jg4Z0Io9.this.yxejkub().njNibPNp) {
                    boolean z11 = this.vo5p9AUA.size() > 0;
                    if (this.gmzPK != null) {
                        while (this.vo5p9AUA.size() > 0) {
                            eszJ2B0a(false);
                        }
                        U080F u080fRjljd6i = Jg4Z0Io9.this.rjljd6i();
                        int iQ1ORKN = Jg4Z0Io9.this.q1ORKN();
                        Headers headers = this.gmzPK;
                        Intrinsics.checkNotNull(headers);
                        u080fRjljd6i.t6NhO2(iQ1ORKN, z10, Hq.Lx1jI.n84TFkA9(headers));
                    } else if (z11) {
                        while (this.vo5p9AUA.size() > 0) {
                            eszJ2B0a(true);
                        }
                    } else if (z10) {
                        Jg4Z0Io9.this.rjljd6i().vY04b(Jg4Z0Io9.this.q1ORKN(), true, null, 0L);
                    }
                }
                Jg4Z0Io9 jg4Z0Io11 = Jg4Z0Io9.this;
                synchronized (jg4Z0Io11) {
                    this.zYD7SXW6 = true;
                    Intrinsics.checkNotNull(jg4Z0Io11, "null cannot be cast to non-null type java.lang.Object");
                    jg4Z0Io11.notifyAll();
                    Unit unit2 = Unit.INSTANCE;
                }
                Jg4Z0Io9.this.rjljd6i().flush();
                Jg4Z0Io9.this.eLbhX59K();
            }
        }

        public final void eszJ2B0a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            synchronized (jg4Z0Io9) {
                try {
                    jg4Z0Io9.rtsRj().n84TFkA9();
                    while (jg4Z0Io9.jAM6dcNA() >= jg4Z0Io9.rJCQt16() && !this.njNibPNp && !this.zYD7SXW6 && jg4Z0Io9.zPJpxWz() == null) {
                        try {
                            jg4Z0Io9.jdF33N();
                        } catch (Throwable th2) {
                            jg4Z0Io9.rtsRj().nyeBEo();
                            throw th2;
                        }
                    }
                    jg4Z0Io9.rtsRj().nyeBEo();
                    jg4Z0Io9.zDWsfFRp();
                    jMin = Math.min(jg4Z0Io9.rJCQt16() - jg4Z0Io9.jAM6dcNA(), this.vo5p9AUA.size());
                    jg4Z0Io9.eTQUrp(jg4Z0Io9.jAM6dcNA() + jMin);
                    z11 = z10 && jMin == this.vo5p9AUA.size();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            Jg4Z0Io9.this.rtsRj().n84TFkA9();
            try {
                Jg4Z0Io9.this.rjljd6i().vY04b(Jg4Z0Io9.this.q1ORKN(), z11, this.vo5p9AUA, jMin);
            } finally {
                Jg4Z0Io9.this.rtsRj().nyeBEo();
            }
        }

        @Override // p090cr.FsJiNjAN, java.io.Flushable
        public void flush() throws IOException {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(jg4Z0Io9)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jg4Z0Io9);
            }
            Jg4Z0Io9 jg4Z0Io10 = Jg4Z0Io9.this;
            synchronized (jg4Z0Io10) {
                jg4Z0Io10.zDWsfFRp();
                Unit unit = Unit.INSTANCE;
            }
            while (this.vo5p9AUA.size() > 0) {
                eszJ2B0a(false);
                Jg4Z0Io9.this.rjljd6i().flush();
            }
        }

        public final boolean ivfTYNl() {
            return this.zYD7SXW6;
        }

        public final boolean osx7Pl0E() {
            return this.njNibPNp;
        }

        @Override // p090cr.FsJiNjAN
        public ECK8f timeout() {
            return Jg4Z0Io9.this.rtsRj();
        }

        @Override // p090cr.FsJiNjAN
        public void write(p090cr.N1vNRFSd source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (!Hq.Lx1jI.aXYSYCVY || !Thread.holdsLock(jg4Z0Io9)) {
                this.vo5p9AUA.write(source, j10);
                while (this.vo5p9AUA.size() >= 16384) {
                    eszJ2B0a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jg4Z0Io9);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends p090cr.RFQ3AA8 {
        public LNd998w() {
        }

        @Override // p090cr.RFQ3AA8
        public void eTQUrp() {
            Jg4Z0Io9.this.dUI84(Oq.AAnYcst.CANCEL);
            Jg4Z0Io9.this.rjljd6i().k3b39g5();
        }

        public final void nyeBEo() throws IOException {
            if (bsO5Vo()) {
                throw sMxPLer(null);
            }
        }

        @Override // p090cr.RFQ3AA8
        public IOException sMxPLer(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements Kuh1mAB7 {
        public boolean fdmP9GD;
        public final long njNibPNp;
        public boolean vo5p9AUA;
        public Headers xINpNt2d;
        public final p090cr.N1vNRFSd gmzPK = new p090cr.N1vNRFSd();
        public final p090cr.N1vNRFSd zYD7SXW6 = new p090cr.N1vNRFSd();

        public RFQ3AA8(long j10, boolean z10) {
            this.njNibPNp = j10;
            this.vo5p9AUA = z10;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            long size;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            synchronized (jg4Z0Io9) {
                this.fdmP9GD = true;
                size = this.zYD7SXW6.size();
                this.zYD7SXW6.eszJ2B0a();
                Intrinsics.checkNotNull(jg4Z0Io9, "null cannot be cast to non-null type java.lang.Object");
                jg4Z0Io9.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
            if (size > 0) {
                q1ORKN(size);
            }
            Jg4Z0Io9.this.eLbhX59K();
        }

        public final p090cr.N1vNRFSd dUI84() {
            return this.gmzPK;
        }

        public final boolean eszJ2B0a() {
            return this.fdmP9GD;
        }

        public final boolean ivfTYNl() {
            return this.vo5p9AUA;
        }

        public final Headers oZ7qYn() {
            return this.xINpNt2d;
        }

        public final p090cr.N1vNRFSd osx7Pl0E() {
            return this.zYD7SXW6;
        }

        public final void q1ORKN(long j10) {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (!Hq.Lx1jI.aXYSYCVY || !Thread.holdsLock(jg4Z0Io9)) {
                Jg4Z0Io9.this.rjljd6i().pRC4y(j10);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jg4Z0Io9);
        }

        public final void qLLw0g(Headers headers) {
            this.xINpNt2d = headers;
        }

        @Override // p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            IOException iOExceptionQLLw0g;
            boolean z10;
            long j11;
            Intrinsics.checkNotNullParameter(sink, "sink");
            long j12 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            while (true) {
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
                synchronized (jg4Z0Io9) {
                    boolean zOZ7qYn = jg4Z0Io9.oZ7qYn();
                    if (zOZ7qYn) {
                        jg4Z0Io9.uYRSwDm().n84TFkA9();
                    }
                    try {
                        if (jg4Z0Io9.zPJpxWz() == null || this.vo5p9AUA) {
                            iOExceptionQLLw0g = null;
                        } else {
                            iOExceptionQLLw0g = jg4Z0Io9.qLLw0g();
                            if (iOExceptionQLLw0g == null) {
                                Oq.AAnYcst aAnYcstZPJpxWz = jg4Z0Io9.zPJpxWz();
                                Intrinsics.checkNotNull(aAnYcstZPJpxWz);
                                iOExceptionQLLw0g = new IMpOqqn(aAnYcstZPJpxWz);
                            }
                        }
                        if (this.fdmP9GD) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.zYD7SXW6.size() > j12) {
                            p090cr.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
                            j11 = n1vNRFSd.read(sink, Math.min(j10, n1vNRFSd.size()));
                            Pq.MY3jR.eLbhX59K(jg4Z0Io9.uTIfLNK0(), j11, 0L, 2, null);
                            long jEszJ2B0a = jg4Z0Io9.uTIfLNK0().eszJ2B0a();
                            if (iOExceptionQLLw0g == null && jEszJ2B0a >= jg4Z0Io9.rjljd6i().cn2fu().eLbhX59K() / 2) {
                                jg4Z0Io9.rjljd6i().dQccS3(jg4Z0Io9.q1ORKN(), jEszJ2B0a);
                                Pq.MY3jR.eLbhX59K(jg4Z0Io9.uTIfLNK0(), 0L, jEszJ2B0a, 1, null);
                            }
                        } else {
                            if (!this.vo5p9AUA && iOExceptionQLLw0g == null) {
                                jg4Z0Io9.jdF33N();
                                z10 = true;
                            }
                            j11 = -1;
                        }
                        if (zOZ7qYn) {
                            jg4Z0Io9.uYRSwDm().nyeBEo();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        if (zOZ7qYn) {
                            jg4Z0Io9.uYRSwDm().nyeBEo();
                        }
                        throw th2;
                    }
                    throw th;
                }
                Jg4Z0Io9.this.rjljd6i().gOqrBax().aXYSYCVY(Jg4Z0Io9.this.q1ORKN(), Jg4Z0Io9.this.uTIfLNK0(), this.zYD7SXW6.size());
                if (!z10) {
                    if (j11 != -1) {
                        return j11;
                    }
                    if (iOExceptionQLLw0g == null) {
                        return -1L;
                    }
                    throw iOExceptionQLLw0g;
                }
                j12 = 0;
            }
        }

        public final void rjljd6i(p090cr.W7Cnq5 source, long j10) throws EOFException {
            boolean z10;
            boolean z11;
            Intrinsics.checkNotNullParameter(source, "source");
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(jg4Z0Io9)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jg4Z0Io9);
            }
            long j11 = j10;
            while (j11 > 0) {
                synchronized (Jg4Z0Io9.this) {
                    z10 = this.vo5p9AUA;
                    z11 = this.zYD7SXW6.size() + j11 > this.njNibPNp;
                    Unit unit = Unit.INSTANCE;
                }
                if (z11) {
                    source.skip(j11);
                    Jg4Z0Io9.this.dUI84(Oq.AAnYcst.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    source.skip(j11);
                    return;
                }
                long j12 = source.read(this.gmzPK, j11);
                if (j12 == -1) {
                    throw new EOFException();
                }
                j11 -= j12;
                Jg4Z0Io9 jg4Z0Io10 = Jg4Z0Io9.this;
                synchronized (jg4Z0Io10) {
                    try {
                        if (this.fdmP9GD) {
                            this.gmzPK.eszJ2B0a();
                        } else {
                            boolean z12 = this.zYD7SXW6.size() == 0;
                            this.zYD7SXW6.ywA25jds(this.gmzPK);
                            if (z12) {
                                Intrinsics.checkNotNull(jg4Z0Io10, "null cannot be cast to non-null type java.lang.Object");
                                jg4Z0Io10.notifyAll();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            q1ORKN(j10);
            Jg4Z0Io9.this.rjljd6i().gOqrBax().aXYSYCVY(Jg4Z0Io9.this.q1ORKN(), Jg4Z0Io9.this.uTIfLNK0(), this.zYD7SXW6.size());
        }

        @Override // p090cr.Kuh1mAB7
        /* JADX INFO: renamed from: timeout */
        public ECK8f getTimeout() {
            return Jg4Z0Io9.this.uYRSwDm();
        }

        public final void zPJpxWz(boolean z10) {
            this.vo5p9AUA = z10;
        }
    }

    public Jg4Z0Io9(int i10, U080F connection, boolean z10, boolean z11, Headers headers) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = connection;
        this.eLbhX59K = new Pq.MY3jR(i10);
        this.ivfTYNl = connection.qCP0O().eLbhX59K();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.osx7Pl0E = arrayDeque;
        this.oZ7qYn = new RFQ3AA8(connection.cn2fu().eLbhX59K(), z11);
        this.rjljd6i = new AAnYcst(z10);
        this.zPJpxWz = new LNd998w();
        this.qLLw0g = new LNd998w();
        if (headers == null) {
            if (!oyaOvpOs()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (oyaOvpOs()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(headers);
        }
    }

    public final void aXYSYCVY(long j10) {
        this.ivfTYNl += j10;
        if (j10 > 0) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final boolean bsO5Vo() {
        boolean z10;
        synchronized (this) {
            z10 = mTWLV().ivfTYNl() && mTWLV().osx7Pl0E().d3penA();
        }
        return z10;
    }

    public final void c1pvtY(p090cr.W7Cnq5 source, int i10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!Hq.Lx1jI.aXYSYCVY || !Thread.holdsLock(this)) {
            mTWLV().rjljd6i(source, i10);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void dUI84(Oq.AAnYcst errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (osx7Pl0E(errorCode, null)) {
            this.aXYSYCVY.xaBTL6e(this.eszJ2B0a, errorCode);
        }
    }

    public final void eImdmIyv(Headers headers, boolean z10) {
        boolean zN84TFkA9;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.dUI84 && headers.get(":status") == null && headers.get(":method") == null) {
                    mTWLV().qLLw0g(headers);
                } else {
                    this.dUI84 = true;
                    this.osx7Pl0E.add(headers);
                }
                if (z10) {
                    mTWLV().zPJpxWz(true);
                }
                zN84TFkA9 = n84TFkA9();
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zN84TFkA9) {
            return;
        }
        this.aXYSYCVY.e0iijGfH(this.eszJ2B0a);
    }

    public final void eLbhX59K() {
        boolean z10;
        boolean zN84TFkA9;
        if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !mTWLV().ivfTYNl() && mTWLV().eszJ2B0a() && (yxejkub().osx7Pl0E() || yxejkub().ivfTYNl());
                zN84TFkA9 = n84TFkA9();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            ivfTYNl(Oq.AAnYcst.CANCEL, null);
        } else {
            if (zN84TFkA9) {
                return;
            }
            this.aXYSYCVY.e0iijGfH(this.eszJ2B0a);
        }
    }

    public final void eTQUrp(long j10) {
        this.zDWsfFRp = j10;
    }

    public final ECK8f gA0EO() {
        return this.qLLw0g;
    }

    public final void ivfTYNl(Oq.AAnYcst rstStatusCode, IOException iOException) {
        Intrinsics.checkNotNullParameter(rstStatusCode, "rstStatusCode");
        if (osx7Pl0E(rstStatusCode, iOException)) {
            this.aXYSYCVY.kHUok5hr(this.eszJ2B0a, rstStatusCode);
        }
    }

    public final long jAM6dcNA() {
        return this.zDWsfFRp;
    }

    public final void jdF33N() throws InterruptedIOException {
        try {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final void mK94T(Oq.AAnYcst errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        synchronized (this) {
            try {
                if (zPJpxWz() == null) {
                    this.q1ORKN = errorCode;
                    Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                    notifyAll();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public RFQ3AA8 mTWLV() {
        return this.oZ7qYn;
    }

    public final boolean n84TFkA9() {
        synchronized (this) {
            try {
                if (zPJpxWz() != null) {
                    return false;
                }
                if (mTWLV().ivfTYNl() || mTWLV().eszJ2B0a()) {
                    if ((yxejkub().osx7Pl0E() || yxejkub().ivfTYNl()) && this.dUI84) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Headers nyeBEo(boolean z10) {
        Headers headers;
        synchronized (this) {
            while (this.osx7Pl0E.isEmpty() && zPJpxWz() == null) {
                try {
                    boolean z11 = z10 || oZ7qYn();
                    if (z11) {
                        this.zPJpxWz.n84TFkA9();
                    }
                    try {
                        jdF33N();
                        if (z11) {
                            this.zPJpxWz.nyeBEo();
                        }
                    } catch (Throwable th2) {
                        if (z11) {
                            this.zPJpxWz.nyeBEo();
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (this.osx7Pl0E.isEmpty()) {
                IOException iOException = this.uTIfLNK0;
                if (iOException != null) {
                    throw iOException;
                }
                Oq.AAnYcst aAnYcstZPJpxWz = zPJpxWz();
                Intrinsics.checkNotNull(aAnYcstZPJpxWz);
                throw new IMpOqqn(aAnYcstZPJpxWz);
            }
            Object objRemoveFirst = this.osx7Pl0E.removeFirst();
            Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "removeFirst(...)");
            headers = (Headers) objRemoveFirst;
        }
        return headers;
    }

    public final boolean oZ7qYn() {
        return !this.aXYSYCVY.fIz14cTt() || yxejkub().ivfTYNl() || yxejkub().osx7Pl0E();
    }

    public final boolean osx7Pl0E(Oq.AAnYcst aAnYcst, IOException iOException) {
        if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (zPJpxWz() != null) {
                return false;
            }
            this.q1ORKN = aAnYcst;
            this.uTIfLNK0 = iOException;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (mTWLV().ivfTYNl() && yxejkub().osx7Pl0E()) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
            this.aXYSYCVY.e0iijGfH(this.eszJ2B0a);
            return true;
        }
    }

    public final boolean oyaOvpOs() {
        return this.aXYSYCVY.fIz14cTt() == ((this.eszJ2B0a & 1) == 1);
    }

    public final int q1ORKN() {
        return this.eszJ2B0a;
    }

    public final IOException qLLw0g() {
        return this.uTIfLNK0;
    }

    public final long rJCQt16() {
        return this.ivfTYNl;
    }

    public final U080F rjljd6i() {
        return this.aXYSYCVY;
    }

    public final LNd998w rtsRj() {
        return this.qLLw0g;
    }

    public final ECK8f sMxPLer() {
        return this.zPJpxWz;
    }

    public final Pq.MY3jR uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final LNd998w uYRSwDm() {
        return this.zPJpxWz;
    }

    public final Headers wtGiK9b() throws IOException {
        Headers headersOZ7qYn;
        synchronized (this) {
            if (!mTWLV().ivfTYNl() || !mTWLV().dUI84().d3penA() || !mTWLV().osx7Pl0E().d3penA()) {
                if (zPJpxWz() == null) {
                    throw new IllegalStateException("too early; can't read the trailers yet");
                }
                IOException iOException = this.uTIfLNK0;
                if (iOException != null) {
                    throw iOException;
                }
                Oq.AAnYcst aAnYcstZPJpxWz = zPJpxWz();
                Intrinsics.checkNotNull(aAnYcstZPJpxWz);
                throw new IMpOqqn(aAnYcstZPJpxWz);
            }
            headersOZ7qYn = mTWLV().oZ7qYn();
            if (headersOZ7qYn == null) {
                headersOZ7qYn = Headers.EMPTY;
            }
        }
        return headersOZ7qYn;
    }

    public AAnYcst yxejkub() {
        return this.rjljd6i;
    }

    public final void zDWsfFRp() throws IOException {
        if (yxejkub().ivfTYNl()) {
            throw new IOException("stream closed");
        }
        if (yxejkub().osx7Pl0E()) {
            throw new IOException("stream finished");
        }
        if (zPJpxWz() != null) {
            IOException iOException = this.uTIfLNK0;
            if (iOException != null) {
                throw iOException;
            }
            Oq.AAnYcst aAnYcstZPJpxWz = zPJpxWz();
            Intrinsics.checkNotNull(aAnYcstZPJpxWz);
            throw new IMpOqqn(aAnYcstZPJpxWz);
        }
    }

    public final Oq.AAnYcst zPJpxWz() {
        Oq.AAnYcst aAnYcst;
        synchronized (this) {
            aAnYcst = this.q1ORKN;
        }
        return aAnYcst;
    }
}
