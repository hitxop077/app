package z4yzqcs;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w implements kh5243.N1vNRFSd {
    public final kh5243.N1vNRFSd njNibPNp;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8 {
        public MY3jR() {
        }

        @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
        public Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            wodoxfe.HicDZW.zPJpxWz(LNd998w.this.vo5p9AUA == null, "The result can only set once!");
            LNd998w.this.vo5p9AUA = mY3jR;
            return "FutureChain[" + LNd998w.this + "]";
        }
    }

    public LNd998w(kh5243.N1vNRFSd n1vNRFSd) {
        this.njNibPNp = (kh5243.N1vNRFSd) wodoxfe.HicDZW.dUI84(n1vNRFSd);
    }

    public static LNd998w aXYSYCVY(kh5243.N1vNRFSd n1vNRFSd) {
        return n1vNRFSd instanceof LNd998w ? (LNd998w) n1vNRFSd : new LNd998w(n1vNRFSd);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.njNibPNp.cancel(z10);
    }

    public boolean eLbhX59K(Object obj) {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.vo5p9AUA;
        if (mY3jR != null) {
            return mY3jR.eLbhX59K(obj);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.njNibPNp.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.njNibPNp.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.njNibPNp.isDone();
    }

    public final LNd998w ivfTYNl(cep38wc.MY3jR mY3jR, Executor executor) {
        return (LNd998w) SFMiYa.c1pvtY(this, mY3jR, executor);
    }

    public final LNd998w mTWLV(z4yzqcs.MY3jR mY3jR, Executor executor) {
        return (LNd998w) SFMiYa.eImdmIyv(this, mY3jR, executor);
    }

    @Override // kh5243.N1vNRFSd
    public void yxejkub(Runnable runnable, Executor executor) {
        this.njNibPNp.yxejkub(runnable, executor);
    }

    public boolean zDWsfFRp(Throwable th2) {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.vo5p9AUA;
        if (mY3jR != null) {
            return mY3jR.osx7Pl0E(th2);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return this.njNibPNp.get(j10, timeUnit);
    }

    public LNd998w() {
        this.njNibPNp = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new MY3jR());
    }
}
