package androidx.room;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r {
    public final long[] aXYSYCVY;
    public final boolean[] eLbhX59K;
    public final ReentrantLock eszJ2B0a = new ReentrantLock();
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NO_OP,
        ADD,
        REMOVE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public AXWzg4r(int i10) {
        this.aXYSYCVY = new long[i10];
        this.eLbhX59K = new boolean[i10];
    }

    public final MY3jR[] aXYSYCVY() {
        MY3jR mY3jR;
        ReentrantLock reentrantLock = this.eszJ2B0a;
        reentrantLock.lock();
        try {
            if (!this.zDWsfFRp) {
                return null;
            }
            this.zDWsfFRp = false;
            int length = this.aXYSYCVY.length;
            MY3jR[] mY3jRArr = new MY3jR[length];
            int i10 = 0;
            boolean z10 = false;
            while (i10 < length) {
                boolean z11 = true;
                boolean z12 = this.aXYSYCVY[i10] > 0;
                boolean[] zArr = this.eLbhX59K;
                if (z12 != zArr[i10]) {
                    zArr[i10] = z12;
                    mY3jR = z12 ? MY3jR.ADD : MY3jR.REMOVE;
                } else {
                    z11 = z10;
                    mY3jR = MY3jR.NO_OP;
                }
                mY3jRArr[i10] = mY3jR;
                i10++;
                z10 = z11;
            }
            return z10 ? mY3jRArr : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean eLbhX59K(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.eszJ2B0a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.aXYSYCVY;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    z10 = true;
                    this.zDWsfFRp = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void eszJ2B0a() {
        ReentrantLock reentrantLock = this.eszJ2B0a;
        reentrantLock.lock();
        try {
            this.zDWsfFRp = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void ivfTYNl() {
        ReentrantLock reentrantLock = this.eszJ2B0a;
        reentrantLock.lock();
        try {
            ArraysKt.fill$default(this.eLbhX59K, false, 0, 0, 6, (Object) null);
            this.zDWsfFRp = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean zDWsfFRp(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.eszJ2B0a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.aXYSYCVY;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    z10 = true;
                    this.zDWsfFRp = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
