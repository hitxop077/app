package androidx.concurrent.futures;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends Throwable {
        public AAnYcst(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements kh5243.N1vNRFSd {
        public final WeakReference njNibPNp;
        public final androidx.concurrent.futures.MY3jR vo5p9AUA = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends androidx.concurrent.futures.MY3jR {
            public MY3jR() {
            }

            @Override // androidx.concurrent.futures.MY3jR
            public String egsKh() {
                MY3jR mY3jR = (MY3jR) LNd998w.this.njNibPNp.get();
                if (mY3jR == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + mY3jR.eszJ2B0a + "]";
            }
        }

        public LNd998w(MY3jR mY3jR) {
            this.njNibPNp = new WeakReference(mY3jR);
        }

        public boolean aXYSYCVY(boolean z10) {
            return this.vo5p9AUA.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
            boolean zCancel = this.vo5p9AUA.cancel(z10);
            if (zCancel && mY3jR != null) {
                mY3jR.aXYSYCVY();
            }
            return zCancel;
        }

        public boolean eLbhX59K(Object obj) {
            return this.vo5p9AUA.f4bPf(obj);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.vo5p9AUA.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.vo5p9AUA.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.vo5p9AUA.isDone();
        }

        public String toString() {
            return this.vo5p9AUA.toString();
        }

        @Override // kh5243.N1vNRFSd
        public void yxejkub(Runnable runnable, Executor executor) {
            this.vo5p9AUA.yxejkub(runnable, executor);
        }

        public boolean zDWsfFRp(Throwable th2) {
            return this.vo5p9AUA.myMyVU(th2);
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            return this.vo5p9AUA.get(j10, timeUnit);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public LNd998w aXYSYCVY;
        public XbU7b eLbhX59K = XbU7b.aNB31q();
        public Object eszJ2B0a;
        public boolean zDWsfFRp;

        public void aXYSYCVY() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K.f4bPf(null);
        }

        public boolean eLbhX59K(Object obj) {
            this.zDWsfFRp = true;
            LNd998w lNd998w = this.aXYSYCVY;
            boolean z10 = lNd998w != null && lNd998w.eLbhX59K(obj);
            if (z10) {
                ivfTYNl();
            }
            return z10;
        }

        public void eszJ2B0a(Runnable runnable, Executor executor) {
            XbU7b xbU7b = this.eLbhX59K;
            if (xbU7b != null) {
                xbU7b.yxejkub(runnable, executor);
            }
        }

        public void finalize() {
            XbU7b xbU7b;
            LNd998w lNd998w = this.aXYSYCVY;
            if (lNd998w != null && !lNd998w.isDone()) {
                lNd998w.zDWsfFRp(new AAnYcst("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.eszJ2B0a));
            }
            if (this.zDWsfFRp || (xbU7b = this.eLbhX59K) == null) {
                return;
            }
            xbU7b.f4bPf(null);
        }

        public final void ivfTYNl() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
        }

        public boolean osx7Pl0E(Throwable th2) {
            this.zDWsfFRp = true;
            LNd998w lNd998w = this.aXYSYCVY;
            boolean z10 = lNd998w != null && lNd998w.zDWsfFRp(th2);
            if (z10) {
                ivfTYNl();
            }
            return z10;
        }

        public boolean zDWsfFRp() {
            this.zDWsfFRp = true;
            LNd998w lNd998w = this.aXYSYCVY;
            boolean z10 = lNd998w != null && lNd998w.aXYSYCVY(true);
            if (z10) {
                ivfTYNl();
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0564RFQ3AA8 {
        Object eszJ2B0a(MY3jR mY3jR);
    }

    public static kh5243.N1vNRFSd eszJ2B0a(InterfaceC0564RFQ3AA8 interfaceC0564RFQ3AA8) {
        MY3jR mY3jR = new MY3jR();
        LNd998w lNd998w = new LNd998w(mY3jR);
        mY3jR.aXYSYCVY = lNd998w;
        mY3jR.eszJ2B0a = interfaceC0564RFQ3AA8.getClass();
        try {
            Object objEszJ2B0a = interfaceC0564RFQ3AA8.eszJ2B0a(mY3jR);
            if (objEszJ2B0a != null) {
                mY3jR.eszJ2B0a = objEszJ2B0a;
                return lNd998w;
            }
        } catch (Exception e10) {
            lNd998w.zDWsfFRp(e10);
        }
        return lNd998w;
    }
}
