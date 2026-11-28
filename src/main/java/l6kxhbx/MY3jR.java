package l6kxhbx;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.ZQB7k;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public static final ThreadLocal dUI84 = new ThreadLocal();
    public RFQ3AA8 zDWsfFRp;
    public final ZQB7k eszJ2B0a = new ZQB7k();
    public final ArrayList aXYSYCVY = new ArrayList();
    public final C1542MY3jR eLbhX59K = new C1542MY3jR();
    public long ivfTYNl = 0;
    public boolean osx7Pl0E = false;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean eszJ2B0a(long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends RFQ3AA8 {
        public final Choreographer aXYSYCVY;
        public final Choreographer.FrameCallback eLbhX59K;

        /* JADX INFO: renamed from: l6kxhbx.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ChoreographerFrameCallbackC1541MY3jR implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC1541MY3jR() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j10) {
                LNd998w.this.eszJ2B0a.eszJ2B0a();
            }
        }

        public LNd998w(C1542MY3jR c1542MY3jR) {
            super(c1542MY3jR);
            this.aXYSYCVY = Choreographer.getInstance();
            this.eLbhX59K = new ChoreographerFrameCallbackC1541MY3jR();
        }

        @Override // l6kxhbx.MY3jR.RFQ3AA8
        public void eszJ2B0a() {
            this.aXYSYCVY.postFrameCallback(this.eLbhX59K);
        }
    }

    /* JADX INFO: renamed from: l6kxhbx.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1542MY3jR {
        public C1542MY3jR() {
        }

        public void eszJ2B0a() {
            MY3jR.this.ivfTYNl = SystemClock.uptimeMillis();
            MY3jR mY3jR = MY3jR.this;
            mY3jR.eLbhX59K(mY3jR.ivfTYNl);
            if (MY3jR.this.aXYSYCVY.size() > 0) {
                MY3jR.this.ivfTYNl().eszJ2B0a();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public final C1542MY3jR eszJ2B0a;

        public RFQ3AA8(C1542MY3jR c1542MY3jR) {
            this.eszJ2B0a = c1542MY3jR;
        }

        public abstract void eszJ2B0a();
    }

    public static MY3jR zDWsfFRp() {
        ThreadLocal threadLocal = dUI84;
        if (threadLocal.get() == null) {
            threadLocal.set(new MY3jR());
        }
        return (MY3jR) threadLocal.get();
    }

    public final void aXYSYCVY() {
        if (this.osx7Pl0E) {
            for (int size = this.aXYSYCVY.size() - 1; size >= 0; size--) {
                if (this.aXYSYCVY.get(size) == null) {
                    this.aXYSYCVY.remove(size);
                }
            }
            this.osx7Pl0E = false;
        }
    }

    public void dUI84(AAnYcst aAnYcst) {
        this.eszJ2B0a.remove(aAnYcst);
        int iIndexOf = this.aXYSYCVY.indexOf(aAnYcst);
        if (iIndexOf >= 0) {
            this.aXYSYCVY.set(iIndexOf, null);
            this.osx7Pl0E = true;
        }
    }

    public void eLbhX59K(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(i10);
            if (aAnYcst != null && osx7Pl0E(aAnYcst, jUptimeMillis)) {
                aAnYcst.eszJ2B0a(j10);
            }
        }
        aXYSYCVY();
    }

    public void eszJ2B0a(AAnYcst aAnYcst, long j10) {
        if (this.aXYSYCVY.size() == 0) {
            ivfTYNl().eszJ2B0a();
        }
        if (!this.aXYSYCVY.contains(aAnYcst)) {
            this.aXYSYCVY.add(aAnYcst);
        }
        if (j10 > 0) {
            this.eszJ2B0a.put(aAnYcst, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    public RFQ3AA8 ivfTYNl() {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = new LNd998w(this.eLbhX59K);
        }
        return this.zDWsfFRp;
    }

    public final boolean osx7Pl0E(AAnYcst aAnYcst, long j10) {
        Long l10 = (Long) this.eszJ2B0a.get(aAnYcst);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.eszJ2B0a.remove(aAnYcst);
        return true;
    }
}
