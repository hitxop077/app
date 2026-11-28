package p738ya;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w implements XbU7b {
    public static final /* synthetic */ AtomicLongFieldUpdater fdmP9GD = AtomicLongFieldUpdater.newUpdater(LNd998w.class, SFConstants.TOP);
    public final int gmzPK;
    public final int njNibPNp;
    private volatile /* synthetic */ long top;
    public final int vo5p9AUA;
    public final int[] xINpNt2d;
    public final AtomicReferenceArray zYD7SXW6;

    public LNd998w(int i10) {
        this.njNibPNp = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("capacity should be positive but it is " + i10).toString());
        }
        if (i10 > 536870911) {
            throw new IllegalArgumentException(("capacity should be less or equal to 536870911 but it is " + i10).toString());
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i10 * 4) - 1) * 2;
        this.vo5p9AUA = iHighestOneBit;
        this.gmzPK = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        this.zYD7SXW6 = new AtomicReferenceArray(iHighestOneBit + 1);
        this.xINpNt2d = new int[iHighestOneBit + 1];
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        XbU7b.MY3jR.eszJ2B0a(this);
    }

    public abstract Object dUI84();

    @Override // p738ya.XbU7b
    public final void dispose() {
        while (true) {
            Object objRjljd6i = rjljd6i();
            if (objRjljd6i == null) {
                return;
            } else {
                ivfTYNl(objRjljd6i);
            }
        }
    }

    public Object eszJ2B0a(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return instance;
    }

    public void ivfTYNl(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // p738ya.XbU7b
    public final Object nTsRtF9() {
        Object objEszJ2B0a;
        Object objRjljd6i = rjljd6i();
        return (objRjljd6i == null || (objEszJ2B0a = eszJ2B0a(objRjljd6i)) == null) ? dUI84() : objEszJ2B0a;
    }

    @Override // p738ya.XbU7b
    public final void nyeBEo(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        qLLw0g(instance);
        if (zPJpxWz(instance)) {
            return;
        }
        ivfTYNl(instance);
    }

    public final void oZ7qYn(int i10) {
        long j10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("index should be positive");
        }
        do {
            j10 = this.top;
            this.xINpNt2d[i10] = (int) (4294967295L & j10);
        } while (!fdmP9GD.compareAndSet(this, j10, ((((j10 >> 32) & 4294967295L) + 1) << 32) | ((long) i10)));
    }

    public final int osx7Pl0E() {
        long j10;
        long j11;
        int i10;
        do {
            j10 = this.top;
            if (j10 == 0) {
                return 0;
            }
            j11 = ((j10 >> 32) & 4294967295L) + 1;
            i10 = (int) (4294967295L & j10);
            if (i10 == 0) {
                return 0;
            }
        } while (!fdmP9GD.compareAndSet(this, j10, (j11 << 32) | ((long) this.xINpNt2d[i10])));
        return i10;
    }

    public void qLLw0g(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    public final Object rjljd6i() {
        int iOsx7Pl0E = osx7Pl0E();
        if (iOsx7Pl0E == 0) {
            return null;
        }
        return this.zYD7SXW6.getAndSet(iOsx7Pl0E, null);
    }

    public final boolean zPJpxWz(Object obj) {
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.gmzPK) + 1;
        for (int i10 = 0; i10 < 8; i10++) {
            if (RFQ3AA8.eszJ2B0a(this.zYD7SXW6, iIdentityHashCode, null, obj)) {
                oZ7qYn(iIdentityHashCode);
                return true;
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = this.vo5p9AUA;
            }
        }
        return false;
    }
}
