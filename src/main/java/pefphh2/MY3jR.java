package pefphh2;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import p4g65ppv.VVpVRy;
import wodoxfe.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends RFQ3AA8 {
    public long q1ORKN;
    public volatile RunnableC2184MY3jR qLLw0g;
    public final Executor rjljd6i;
    public long uTIfLNK0;
    public Handler uYRSwDm;
    public volatile RunnableC2184MY3jR zPJpxWz;

    /* JADX INFO: renamed from: pefphh2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class RunnableC2184MY3jR extends LNd998w implements Runnable {
        public boolean ca3iT;
        public final CountDownLatch zigsCJW = new CountDownLatch(1);

        public RunnableC2184MY3jR() {
        }

        @Override // pefphh2.LNd998w
        public void dUI84(Object obj) {
            try {
                MY3jR.this.nyeBEo(this, obj);
            } finally {
                this.zigsCJW.countDown();
            }
        }

        @Override // pefphh2.LNd998w
        public void oZ7qYn(Object obj) {
            try {
                MY3jR.this.wtGiK9b(this, obj);
            } finally {
                this.zigsCJW.countDown();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.ca3iT = false;
            MY3jR.this.jdF33N();
        }

        @Override // pefphh2.LNd998w
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public Object aXYSYCVY(Void... voidArr) {
            try {
                return MY3jR.this.egsKh();
            } catch (VVpVRy e10) {
                if (osx7Pl0E()) {
                    return null;
                }
                throw e10;
            }
        }
    }

    public MY3jR(Context context) {
        this(context, LNd998w.pz7TsV);
    }

    @Override // pefphh2.RFQ3AA8
    public void dUI84(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dUI84(str, fileDescriptor, printWriter, strArr);
        if (this.zPJpxWz != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.zPJpxWz);
            printWriter.print(" waiting=");
            printWriter.println(this.zPJpxWz.ca3iT);
        }
        if (this.qLLw0g != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.qLLw0g);
            printWriter.print(" waiting=");
            printWriter.println(this.qLLw0g.ca3iT);
        }
        if (this.q1ORKN != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            Lx1jI.eLbhX59K(this.q1ORKN, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            Lx1jI.aXYSYCVY(this.uTIfLNK0, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    public Object egsKh() {
        return fk0tr();
    }

    public abstract Object fk0tr();

    public boolean gA0EO() {
        return this.qLLw0g != null;
    }

    public void jdF33N() {
        if (this.qLLw0g != null || this.zPJpxWz == null) {
            return;
        }
        if (this.zPJpxWz.ca3iT) {
            this.zPJpxWz.ca3iT = false;
            this.uYRSwDm.removeCallbacks(this.zPJpxWz);
        }
        if (this.q1ORKN <= 0 || SystemClock.uptimeMillis() >= this.uTIfLNK0 + this.q1ORKN) {
            this.zPJpxWz.eLbhX59K(this.rjljd6i, null);
        } else {
            this.zPJpxWz.ca3iT = true;
            this.uYRSwDm.postAtTime(this.zPJpxWz, this.uTIfLNK0 + this.q1ORKN);
        }
    }

    @Override // pefphh2.RFQ3AA8
    public void mTWLV() {
        super.mTWLV();
        aXYSYCVY();
        this.zPJpxWz = new RunnableC2184MY3jR();
        jdF33N();
    }

    public void nyeBEo(RunnableC2184MY3jR runnableC2184MY3jR, Object obj) {
        z3luKc(obj);
        if (this.qLLw0g == runnableC2184MY3jR) {
            bsO5Vo();
            this.uTIfLNK0 = SystemClock.uptimeMillis();
            this.qLLw0g = null;
            ivfTYNl();
            jdF33N();
        }
    }

    @Override // pefphh2.RFQ3AA8
    public boolean uYRSwDm() {
        if (this.zPJpxWz == null) {
            return false;
        }
        if (!this.zDWsfFRp) {
            this.dUI84 = true;
        }
        if (this.qLLw0g != null) {
            if (this.zPJpxWz.ca3iT) {
                this.zPJpxWz.ca3iT = false;
                this.uYRSwDm.removeCallbacks(this.zPJpxWz);
            }
            this.zPJpxWz = null;
            return false;
        }
        if (this.zPJpxWz.ca3iT) {
            this.zPJpxWz.ca3iT = false;
            this.uYRSwDm.removeCallbacks(this.zPJpxWz);
            this.zPJpxWz = null;
            return false;
        }
        boolean zEszJ2B0a = this.zPJpxWz.eszJ2B0a(false);
        if (zEszJ2B0a) {
            this.qLLw0g = this.zPJpxWz;
            eTQUrp();
        }
        this.zPJpxWz = null;
        return zEszJ2B0a;
    }

    public void wtGiK9b(RunnableC2184MY3jR runnableC2184MY3jR, Object obj) {
        if (this.zPJpxWz != runnableC2184MY3jR) {
            nyeBEo(runnableC2184MY3jR, obj);
            return;
        }
        if (zPJpxWz()) {
            z3luKc(obj);
            return;
        }
        eLbhX59K();
        this.uTIfLNK0 = SystemClock.uptimeMillis();
        this.zPJpxWz = null;
        osx7Pl0E(obj);
    }

    public MY3jR(Context context, Executor executor) {
        super(context);
        this.uTIfLNK0 = -10000L;
        this.rjljd6i = executor;
    }

    public void eTQUrp() {
    }

    public void z3luKc(Object obj) {
    }
}
