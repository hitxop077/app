package Lq;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VI3TfJlk {
    public final int aXYSYCVY;
    public final Kq.RFQ3AA8 dUI84;
    public final XbU7b eLbhX59K;
    public final Kq.LNd998w eszJ2B0a;
    public final long ivfTYNl;
    public final RFQ3AA8 oZ7qYn;
    public volatile Map osx7Pl0E;
    public final ConcurrentLinkedQueue rjljd6i;
    public final Function3 zDWsfFRp;
    public static final AAnYcst zPJpxWz = new AAnYcst(null);
    public static AtomicReferenceFieldUpdater qLLw0g = AtomicReferenceFieldUpdater.newUpdater(VI3TfJlk.class, Map.class, "osx7Pl0E");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Kq.MY3jR {
        public RFQ3AA8(String str) {
            super(str, false, 2, null);
        }

        @Override // Kq.MY3jR
        public long osx7Pl0E() {
            return VI3TfJlk.this.aXYSYCVY(System.nanoTime());
        }
    }

    public VI3TfJlk(Kq.LNd998w taskRunner, int i10, long j10, TimeUnit timeUnit, XbU7b connectionListener, Function3 exchangeFinderFactory) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
        Intrinsics.checkNotNullParameter(exchangeFinderFactory, "exchangeFinderFactory");
        this.eszJ2B0a = taskRunner;
        this.aXYSYCVY = i10;
        this.eLbhX59K = connectionListener;
        this.zDWsfFRp = exchangeFinderFactory;
        this.ivfTYNl = timeUnit.toNanos(j10);
        this.osx7Pl0E = MapsKt.emptyMap();
        this.dUI84 = taskRunner.qLLw0g();
        this.oZ7qYn = new RFQ3AA8(Hq.Lx1jI.eLbhX59K + " ConnectionPool connection closer");
        this.rjljd6i = new ConcurrentLinkedQueue();
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j10).toString());
    }

    public final long aXYSYCVY(long j10) {
        Map map = this.osx7Pl0E;
        Iterator it2 = map.values().iterator();
        U080F u080f = null;
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        Iterator it3 = this.rjljd6i.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(map.get(((U080F) it3.next()).osx7Pl0E().address()));
        }
        long j11 = (j10 - this.ivfTYNl) + 1;
        Iterator it4 = this.rjljd6i.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        int i10 = 0;
        U080F u080f2 = null;
        U080F u080f3 = null;
        long j12 = Long.MAX_VALUE;
        int i11 = 0;
        while (it4.hasNext()) {
            U080F u080f4 = (U080F) it4.next();
            Intrinsics.checkNotNull(u080f4);
            synchronized (u080f4) {
                if (rjljd6i(u080f4, j10) > 0) {
                    i11++;
                } else {
                    long jZPJpxWz = u080f4.zPJpxWz();
                    if (jZPJpxWz < j11) {
                        u080f2 = u080f4;
                        j11 = jZPJpxWz;
                    }
                    if (oZ7qYn(map, u080f4)) {
                        i10++;
                        if (jZPJpxWz < j12) {
                            u080f3 = u080f4;
                            j12 = jZPJpxWz;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        if (u080f2 != null) {
            u080f = u080f2;
        } else if (i10 > this.aXYSYCVY) {
            j11 = j12;
            u080f = u080f3;
        } else {
            j11 = -1;
        }
        if (u080f == null) {
            if (u080f3 != null) {
                return (j12 + this.ivfTYNl) - j10;
            }
            if (i11 > 0) {
                return this.ivfTYNl;
            }
            return -1L;
        }
        synchronized (u080f) {
            if (!u080f.oZ7qYn().isEmpty()) {
                return 0L;
            }
            if (u080f.zPJpxWz() != j11) {
                return 0L;
            }
            u080f.bsO5Vo(true);
            this.rjljd6i.remove(u080f);
            android.support.v4.media.MY3jR.eszJ2B0a(map.get(u080f.osx7Pl0E().address()));
            Hq.Lx1jI.rjljd6i(u080f.socket());
            this.eLbhX59K.osx7Pl0E(u080f);
            if (this.rjljd6i.isEmpty()) {
                this.dUI84.eszJ2B0a();
            }
            return 0L;
        }
    }

    public final int dUI84() {
        boolean zIsEmpty;
        ConcurrentLinkedQueue<U080F> concurrentLinkedQueue = this.rjljd6i;
        int i10 = 0;
        if (concurrentLinkedQueue != null && concurrentLinkedQueue.isEmpty()) {
            return 0;
        }
        for (U080F u080f : concurrentLinkedQueue) {
            Intrinsics.checkNotNull(u080f);
            synchronized (u080f) {
                zIsEmpty = u080f.oZ7qYn().isEmpty();
            }
            if (zIsEmpty && (i10 = i10 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i10;
    }

    public final boolean eLbhX59K(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (Hq.Lx1jI.aXYSYCVY && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.qLLw0g() && this.aXYSYCVY != 0) {
            qLLw0g();
            return false;
        }
        connection.bsO5Vo(true);
        this.rjljd6i.remove(connection);
        if (this.rjljd6i.isEmpty()) {
            this.dUI84.eszJ2B0a();
        }
        uTIfLNK0(connection.osx7Pl0E().address());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:9:0x002a, B:14:0x0033, B:17:0x003a), top: B:38:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:9:0x002a, B:14:0x0033, B:17:0x003a), top: B:38:0x002a }] */
    public final U080F eszJ2B0a(boolean z10, Address address, W7Cnq5 connectionUser, List list, boolean z11) {
        boolean z12;
        boolean zQLLw0g;
        Socket socketOyaOvpOs;
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(connectionUser, "connectionUser");
        Iterator it2 = this.rjljd6i.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            U080F u080f = (U080F) it2.next();
            Intrinsics.checkNotNull(u080f);
            synchronized (u080f) {
                z12 = false;
                if (z11) {
                    try {
                        if (u080f.mTWLV()) {
                            if (!u080f.uYRSwDm(address, list)) {
                                connectionUser.zPJpxWz(u080f);
                                z12 = true;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else if (!u080f.uYRSwDm(address, list)) {
                    connectionUser.zPJpxWz(u080f);
                    z12 = true;
                }
            }
            if (z12) {
                if (u080f.yxejkub(z10)) {
                    return u080f;
                }
                synchronized (u080f) {
                    zQLLw0g = u080f.qLLw0g();
                    u080f.bsO5Vo(true);
                    socketOyaOvpOs = connectionUser.oyaOvpOs();
                }
                if (socketOyaOvpOs != null) {
                    Hq.Lx1jI.rjljd6i(socketOyaOvpOs);
                    this.eLbhX59K.osx7Pl0E(u080f);
                } else if (!zQLLw0g) {
                    this.eLbhX59K.oZ7qYn(u080f);
                }
            }
        }
        return null;
    }

    public final void ivfTYNl() {
        Iterator it2 = this.rjljd6i.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            Socket socket = null;
            if (!it2.hasNext()) {
                break;
            }
            U080F u080f = (U080F) it2.next();
            Intrinsics.checkNotNull(u080f);
            synchronized (u080f) {
                if (u080f.oZ7qYn().isEmpty()) {
                    it2.remove();
                    u080f.bsO5Vo(true);
                    socket = u080f.socket();
                }
            }
            if (socket != null) {
                Hq.Lx1jI.rjljd6i(socket);
                this.eLbhX59K.osx7Pl0E(u080f);
            }
        }
        if (this.rjljd6i.isEmpty()) {
            this.dUI84.eszJ2B0a();
        }
        Iterator it3 = this.osx7Pl0E.values().iterator();
        while (it3.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it3.next());
            q1ORKN(null);
        }
    }

    public final boolean oZ7qYn(Map map, U080F u080f) {
        android.support.v4.media.MY3jR.eszJ2B0a(map.get(u080f.osx7Pl0E().address()));
        return true;
    }

    public final XbU7b osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final void q1ORKN(MY3jR mY3jR) {
        throw null;
    }

    public final void qLLw0g() {
        Kq.RFQ3AA8.uTIfLNK0(this.dUI84, this.oZ7qYn, 0L, 2, null);
    }

    public final int rjljd6i(U080F u080f, long j10) {
        if (Hq.Lx1jI.aXYSYCVY && !Thread.holdsLock(u080f)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + u080f);
        }
        List listOZ7qYn = u080f.oZ7qYn();
        int i10 = 0;
        while (i10 < listOZ7qYn.size()) {
            Reference reference = (Reference) listOZ7qYn.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().uYRSwDm("A connection to " + u080f.route().address().url() + " was leaked. Did you forget to close a response body?", ((SFMiYa.AAnYcst) reference).eszJ2B0a());
                listOZ7qYn.remove(i10);
                if (listOZ7qYn.isEmpty()) {
                    u080f.n84TFkA9(j10 - this.ivfTYNl);
                    return 0;
                }
            }
        }
        return listOZ7qYn.size();
    }

    public final void uTIfLNK0(Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        android.support.v4.media.MY3jR.eszJ2B0a(this.osx7Pl0E.get(address));
    }

    public final int zDWsfFRp() {
        return this.rjljd6i.size();
    }

    public final void zPJpxWz(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!Hq.Lx1jI.aXYSYCVY || Thread.holdsLock(connection)) {
            this.rjljd6i.add(connection);
            qLLw0g();
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }
}
