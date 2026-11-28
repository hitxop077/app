package p090cr;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH implements Closeable, AutoCloseable {
    public int gmzPK;
    public final boolean njNibPNp;
    public boolean vo5p9AUA;
    public final ReentrantLock zYD7SXW6 = AL02fFI.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Kuh1mAB7 {
        public boolean gmzPK;
        public final JQAVH njNibPNp;
        public long vo5p9AUA;

        public MY3jR(JQAVH fileHandle, long j10) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.njNibPNp = fileHandle;
            this.vo5p9AUA = j10;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            if (this.gmzPK) {
                return;
            }
            this.gmzPK = true;
            ReentrantLock reentrantLockOZ7qYn = this.njNibPNp.oZ7qYn();
            reentrantLockOZ7qYn.lock();
            try {
                this.njNibPNp.gmzPK--;
                if (this.njNibPNp.gmzPK == 0 && this.njNibPNp.vo5p9AUA) {
                    Unit unit = Unit.INSTANCE;
                    reentrantLockOZ7qYn.unlock();
                    this.njNibPNp.rjljd6i();
                    return;
                }
                reentrantLockOZ7qYn.unlock();
            } catch (Throwable th2) {
                reentrantLockOZ7qYn.unlock();
                throw th2;
            }
        }

        @Override // p090cr.Kuh1mAB7
        public long read(N1vNRFSd sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.gmzPK) {
                throw new IllegalStateException("closed");
            }
            long jQ1ORKN = this.njNibPNp.q1ORKN(this.vo5p9AUA, sink, j10);
            if (jQ1ORKN != -1) {
                this.vo5p9AUA += jQ1ORKN;
            }
            return jQ1ORKN;
        }

        @Override // p090cr.Kuh1mAB7
        public ECK8f timeout() {
            return ECK8f.osx7Pl0E;
        }
    }

    public JQAVH(boolean z10) {
        this.njNibPNp = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.zYD7SXW6;
        reentrantLock.lock();
        try {
            if (this.vo5p9AUA) {
                reentrantLock.unlock();
                return;
            }
            this.vo5p9AUA = true;
            if (this.gmzPK != 0) {
                reentrantLock.unlock();
                return;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            rjljd6i();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final ReentrantLock oZ7qYn() {
        return this.zYD7SXW6;
    }

    public final long q1ORKN(long j10, N1vNRFSd n1vNRFSd, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (j13 < j12) {
            YcaGN ycaGNGOqrBax = n1vNRFSd.gOqrBax(1);
            byte[] bArr = ycaGNGOqrBax.eszJ2B0a;
            int i10 = ycaGNGOqrBax.eLbhX59K;
            int iZPJpxWz = zPJpxWz(j13, bArr, i10, (int) Math.min(j12 - j13, 8192 - i10));
            if (iZPJpxWz == -1) {
                if (ycaGNGOqrBax.aXYSYCVY == ycaGNGOqrBax.eLbhX59K) {
                    n1vNRFSd.njNibPNp = ycaGNGOqrBax.aXYSYCVY();
                    CWlPQz9u.aXYSYCVY(ycaGNGOqrBax);
                }
                if (j10 != j13) {
                    break;
                }
                return -1L;
            }
            ycaGNGOqrBax.eLbhX59K += iZPJpxWz;
            long j14 = iZPJpxWz;
            j13 += j14;
            n1vNRFSd.z3luKc(n1vNRFSd.size() + j14);
        }
        return j13 - j10;
    }

    public abstract long qLLw0g();

    public abstract void rjljd6i();

    public final long size() {
        ReentrantLock reentrantLock = this.zYD7SXW6;
        reentrantLock.lock();
        try {
            if (this.vo5p9AUA) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return qLLw0g();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final Kuh1mAB7 uTIfLNK0(long j10) {
        ReentrantLock reentrantLock = this.zYD7SXW6;
        reentrantLock.lock();
        try {
            if (this.vo5p9AUA) {
                throw new IllegalStateException("closed");
            }
            this.gmzPK++;
            reentrantLock.unlock();
            return new MY3jR(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public abstract int zPJpxWz(long j10, byte[] bArr, int i10, int i11);
}
