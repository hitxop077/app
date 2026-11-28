package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZTkvew3 {
    public static Executor ivfTYNl = Executors.newCachedThreadPool(new j05nfv3.W7Cnq5());
    public final Set aXYSYCVY;
    public final Handler eLbhX59K;
    public final Set eszJ2B0a;
    public volatile Kuh1mAB7 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends FutureTask {
        public ZTkvew3 njNibPNp;

        public MY3jR(ZTkvew3 zTkvew3, Callable callable) {
            super(callable);
            this.njNibPNp = zTkvew3;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.njNibPNp.q1ORKN((Kuh1mAB7) get());
                } catch (InterruptedException | ExecutionException e10) {
                    this.njNibPNp.q1ORKN(new Kuh1mAB7(e10));
                }
            } finally {
                this.njNibPNp = null;
            }
        }
    }

    public ZTkvew3(Callable callable) {
        this(callable, false);
    }

    public final void dUI84() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            oZ7qYn();
        } else {
            this.eLbhX59K.post(new Runnable() { // from class: com.airbnb.lottie.ECK8f
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.oZ7qYn();
                }
            });
        }
    }

    public synchronized ZTkvew3 eLbhX59K(YcaGN ycaGN) {
        try {
            Kuh1mAB7 kuh1mAB7 = this.zDWsfFRp;
            if (kuh1mAB7 != null && kuh1mAB7.eszJ2B0a() != null) {
                ycaGN.onResult(kuh1mAB7.eszJ2B0a());
            }
            this.aXYSYCVY.add(ycaGN);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public Kuh1mAB7 ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void oZ7qYn() {
        Kuh1mAB7 kuh1mAB7 = this.zDWsfFRp;
        if (kuh1mAB7 == null) {
            return;
        }
        if (kuh1mAB7.aXYSYCVY() != null) {
            rjljd6i(kuh1mAB7.aXYSYCVY());
        } else {
            osx7Pl0E(kuh1mAB7.eszJ2B0a());
        }
    }

    public final synchronized void osx7Pl0E(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.aXYSYCVY);
        if (arrayList.isEmpty()) {
            j05nfv3.XbU7b.zDWsfFRp("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((YcaGN) it2.next()).onResult(th2);
        }
    }

    public final void q1ORKN(Kuh1mAB7 kuh1mAB7) {
        if (this.zDWsfFRp != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.zDWsfFRp = kuh1mAB7;
        dUI84();
    }

    public synchronized ZTkvew3 qLLw0g(YcaGN ycaGN) {
        this.eszJ2B0a.remove(ycaGN);
        return this;
    }

    public final synchronized void rjljd6i(Object obj) {
        Iterator it2 = new ArrayList(this.eszJ2B0a).iterator();
        while (it2.hasNext()) {
            ((YcaGN) it2.next()).onResult(obj);
        }
    }

    public synchronized ZTkvew3 zDWsfFRp(YcaGN ycaGN) {
        try {
            Kuh1mAB7 kuh1mAB7 = this.zDWsfFRp;
            if (kuh1mAB7 != null && kuh1mAB7.aXYSYCVY() != null) {
                ycaGN.onResult(kuh1mAB7.aXYSYCVY());
            }
            this.eszJ2B0a.add(ycaGN);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public synchronized ZTkvew3 zPJpxWz(YcaGN ycaGN) {
        this.aXYSYCVY.remove(ycaGN);
        return this;
    }

    public ZTkvew3(Object obj) {
        this.eszJ2B0a = new LinkedHashSet(1);
        this.aXYSYCVY = new LinkedHashSet(1);
        this.eLbhX59K = new Handler(Looper.getMainLooper());
        this.zDWsfFRp = null;
        q1ORKN(new Kuh1mAB7(obj));
    }

    public ZTkvew3(Callable callable, boolean z10) {
        this.eszJ2B0a = new LinkedHashSet(1);
        this.aXYSYCVY = new LinkedHashSet(1);
        this.eLbhX59K = new Handler(Looper.getMainLooper());
        this.zDWsfFRp = null;
        if (z10) {
            try {
                q1ORKN((Kuh1mAB7) callable.call());
                return;
            } catch (Throwable th2) {
                q1ORKN(new Kuh1mAB7(th2));
                return;
            }
        }
        ivfTYNl.execute(new MY3jR(this, callable));
    }
}
