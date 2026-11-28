package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.HicDZW;
import com.google.android.gms.common.api.N1vNRFSd;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.VVpVRy;
import com.google.android.gms.common.api.W7Cnq5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import jcwfs78.FOuNY;
import jcwfs78.QeEV5ji;
import jcwfs78.S104V;
import jcwfs78.Xad7syi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BasePendingResult<R extends Bv3FS> extends W7Cnq5 {
    public static final ThreadLocal uYRSwDm = new QeEV5ji();
    public final MY3jR aXYSYCVY;
    public final WeakReference eLbhX59K;
    public Bv3FS oZ7qYn;
    public VVpVRy osx7Pl0E;
    public boolean q1ORKN;
    public boolean qLLw0g;
    private Xad7syi resultGuardian;
    public Status rjljd6i;
    public volatile boolean zPJpxWz;
    public final Object eszJ2B0a = new Object();
    public final CountDownLatch zDWsfFRp = new CountDownLatch(1);
    public final ArrayList ivfTYNl = new ArrayList();
    public final AtomicReference dUI84 = new AtomicReference();
    public boolean uTIfLNK0 = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends ir9vwy.VVpVRy {
        public MY3jR(Looper looper) {
            super(looper);
        }

        public final void eszJ2B0a(VVpVRy vVpVRy, Bv3FS bv3FS) {
            ThreadLocal threadLocal = BasePendingResult.uYRSwDm;
            sendMessage(obtainMessage(1, new Pair((VVpVRy) f5zilcb.VVpVRy.uTIfLNK0(vVpVRy), bv3FS)));
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    new Exception();
                    return;
                } else {
                    ((BasePendingResult) message.obj).oZ7qYn(Status.dNE3s);
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            VVpVRy vVpVRy = (VVpVRy) pair.first;
            Bv3FS bv3FS = (Bv3FS) pair.second;
            try {
                vVpVRy.osx7Pl0E(bv3FS);
            } catch (RuntimeException e10) {
                BasePendingResult.mTWLV(bv3FS);
                throw e10;
            }
        }
    }

    public BasePendingResult(N1vNRFSd n1vNRFSd) {
        this.aXYSYCVY = new MY3jR(n1vNRFSd != null ? n1vNRFSd.qLLw0g() : Looper.getMainLooper());
        this.eLbhX59K = new WeakReference(n1vNRFSd);
    }

    public static void mTWLV(Bv3FS bv3FS) {
        if (bv3FS instanceof HicDZW) {
            try {
                ((HicDZW) bv3FS).release();
            } catch (RuntimeException unused) {
                "Unable to release ".concat(String.valueOf(bv3FS));
            }
        }
    }

    public abstract Bv3FS dUI84(Status status);

    @Override // com.google.android.gms.common.api.W7Cnq5
    public final void eLbhX59K(W7Cnq5.MY3jR mY3jR) {
        f5zilcb.VVpVRy.aXYSYCVY(mY3jR != null, "Callback cannot be null.");
        synchronized (this.eszJ2B0a) {
            try {
                if (zPJpxWz()) {
                    mY3jR.eszJ2B0a(this.rjljd6i);
                } else {
                    this.ivfTYNl.add(mY3jR);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.api.W7Cnq5
    public final void ivfTYNl(VVpVRy vVpVRy) {
        synchronized (this.eszJ2B0a) {
            try {
                if (vVpVRy == null) {
                    this.osx7Pl0E = null;
                    return;
                }
                f5zilcb.VVpVRy.jAM6dcNA(!this.zPJpxWz, "Result has already been consumed.");
                f5zilcb.VVpVRy.jAM6dcNA(true, "Cannot set callbacks if then() has been called.");
                if (rjljd6i()) {
                    return;
                }
                if (zPJpxWz()) {
                    this.aXYSYCVY.eszJ2B0a(vVpVRy, q1ORKN());
                } else {
                    this.osx7Pl0E = vVpVRy;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void jAM6dcNA(FOuNY fOuNY) {
        this.dUI84.set(fOuNY);
    }

    public final void oZ7qYn(Status status) {
        synchronized (this.eszJ2B0a) {
            try {
                if (!zPJpxWz()) {
                    qLLw0g(dUI84(status));
                    this.q1ORKN = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void osx7Pl0E() {
        synchronized (this.eszJ2B0a) {
            try {
                if (!this.qLLw0g && !this.zPJpxWz) {
                    mTWLV(this.oZ7qYn);
                    this.qLLw0g = true;
                    uTIfLNK0(dUI84(Status.i2VlO));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Bv3FS q1ORKN() {
        Bv3FS bv3FS;
        synchronized (this.eszJ2B0a) {
            f5zilcb.VVpVRy.jAM6dcNA(!this.zPJpxWz, "Result has already been consumed.");
            f5zilcb.VVpVRy.jAM6dcNA(zPJpxWz(), "Result is not ready.");
            bv3FS = this.oZ7qYn;
            this.oZ7qYn = null;
            this.osx7Pl0E = null;
            this.zPJpxWz = true;
        }
        FOuNY fOuNY = (FOuNY) this.dUI84.getAndSet(null);
        if (fOuNY != null) {
            fOuNY.eszJ2B0a.eszJ2B0a.remove(this);
        }
        return (Bv3FS) f5zilcb.VVpVRy.uTIfLNK0(bv3FS);
    }

    public final void qLLw0g(Bv3FS bv3FS) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.q1ORKN || this.qLLw0g) {
                    mTWLV(bv3FS);
                    return;
                }
                zPJpxWz();
                f5zilcb.VVpVRy.jAM6dcNA(!zPJpxWz(), "Results have already been set");
                f5zilcb.VVpVRy.jAM6dcNA(!this.zPJpxWz, "Result has already been consumed");
                uTIfLNK0(bv3FS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean rJCQt16() {
        boolean zRjljd6i;
        synchronized (this.eszJ2B0a) {
            try {
                if (((N1vNRFSd) this.eLbhX59K.get()) == null || !this.uTIfLNK0) {
                    osx7Pl0E();
                }
                zRjljd6i = rjljd6i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zRjljd6i;
    }

    public final boolean rjljd6i() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            z10 = this.qLLw0g;
        }
        return z10;
    }

    public final void uTIfLNK0(Bv3FS bv3FS) {
        this.oZ7qYn = bv3FS;
        this.rjljd6i = bv3FS.ivfTYNl();
        this.zDWsfFRp.countDown();
        S104V s104v = null;
        if (this.qLLw0g) {
            this.osx7Pl0E = null;
        } else {
            VVpVRy vVpVRy = this.osx7Pl0E;
            if (vVpVRy != null) {
                this.aXYSYCVY.removeMessages(2);
                this.aXYSYCVY.eszJ2B0a(vVpVRy, q1ORKN());
            } else if (this.oZ7qYn instanceof HicDZW) {
                this.resultGuardian = new Xad7syi(this, s104v);
            }
        }
        ArrayList arrayList = this.ivfTYNl;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((W7Cnq5.MY3jR) arrayList.get(i10)).eszJ2B0a(this.rjljd6i);
        }
        this.ivfTYNl.clear();
    }

    public final void yxejkub() {
        boolean z10 = true;
        if (!this.uTIfLNK0 && !((Boolean) uYRSwDm.get()).booleanValue()) {
            z10 = false;
        }
        this.uTIfLNK0 = z10;
    }

    @Override // com.google.android.gms.common.api.W7Cnq5
    public final Bv3FS zDWsfFRp(long j10, TimeUnit timeUnit) {
        if (j10 > 0) {
            f5zilcb.VVpVRy.q1ORKN("await must not be called on the UI thread when time is greater than zero.");
        }
        f5zilcb.VVpVRy.jAM6dcNA(!this.zPJpxWz, "Result has already been consumed.");
        f5zilcb.VVpVRy.jAM6dcNA(true, "Cannot await if then() has been called.");
        try {
            if (!this.zDWsfFRp.await(j10, timeUnit)) {
                oZ7qYn(Status.dNE3s);
            }
        } catch (InterruptedException unused) {
            oZ7qYn(Status.vskcqLTQ);
        }
        f5zilcb.VVpVRy.jAM6dcNA(zPJpxWz(), "Result is not ready.");
        return q1ORKN();
    }

    public final boolean zPJpxWz() {
        return this.zDWsfFRp.getCount() == 0;
    }
}
