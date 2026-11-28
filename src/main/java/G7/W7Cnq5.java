package G7;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ypmo8tp.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 extends E7.MY3jR {
    public final Activity aXYSYCVY;
    public JQAVH dUI84;
    public final H7.MY3jR eLbhX59K;
    public final ReentrantLock ivfTYNl;
    public final Lazy oZ7qYn;
    public final ConcurrentHashMap osx7Pl0E;
    public final Lazy rjljd6i;
    public final boolean zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends E7.MY3jR.RFQ3AA8 {
        public final /* synthetic */ W7Cnq5 aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(W7Cnq5 w7Cnq5, String componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            this.aXYSYCVY = w7Cnq5;
            this.eszJ2B0a = componentName;
        }

        public static final void dUI84(final W7Cnq5 w7Cnq5, final MY3jR mY3jR) {
            JQAVH jqavh;
            ReentrantLock reentrantLock = w7Cnq5.ivfTYNl;
            reentrantLock.lock();
            try {
                I7.MY3jR mY3jR2 = (I7.MY3jR) w7Cnq5.osx7Pl0E.remove(mY3jR.eszJ2B0a);
                if (mY3jR2 != null && (jqavh = w7Cnq5.dUI84) != null) {
                    I7.MY3jR mY3jREszJ2B0a = J7.MY3jR.eszJ2B0a.eszJ2B0a(jqavh.aXYSYCVY());
                    final I7.MY3jR mY3jR3 = new I7.MY3jR(mY3jREszJ2B0a.eLbhX59K() - mY3jR2.eLbhX59K(), mY3jREszJ2B0a.aXYSYCVY() - mY3jR2.aXYSYCVY(), mY3jREszJ2B0a.eszJ2B0a() - mY3jR2.eszJ2B0a());
                    w7Cnq5.rJCQt16().post(new Runnable() { // from class: G7.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            W7Cnq5.MY3jR.oZ7qYn(w7Cnq5, mY3jR, mY3jR3);
                        }
                    });
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        public static final void oZ7qYn(W7Cnq5 w7Cnq5, MY3jR mY3jR, I7.MY3jR mY3jR2) {
            w7Cnq5.eLbhX59K.eszJ2B0a(mY3jR.eszJ2B0a, mY3jR2);
        }

        public static final void osx7Pl0E(W7Cnq5 w7Cnq5, MY3jR mY3jR) {
            ReentrantLock reentrantLock = w7Cnq5.ivfTYNl;
            reentrantLock.lock();
            try {
                JQAVH jqavh = w7Cnq5.dUI84;
                if (jqavh != null) {
                    w7Cnq5.osx7Pl0E.put(mY3jR.eszJ2B0a, J7.MY3jR.eszJ2B0a.eszJ2B0a(jqavh.aXYSYCVY()));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // E7.MY3jR.RFQ3AA8
        public void aXYSYCVY() {
            if (this.aXYSYCVY.zDWsfFRp) {
                Handler handlerYxejkub = this.aXYSYCVY.yxejkub();
                final W7Cnq5 w7Cnq5 = this.aXYSYCVY;
                handlerYxejkub.post(new Runnable() { // from class: G7.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.MY3jR.dUI84(w7Cnq5, this);
                    }
                });
            }
        }

        @Override // E7.MY3jR.RFQ3AA8
        public void eszJ2B0a() {
            if (this.aXYSYCVY.zDWsfFRp) {
                Handler handlerYxejkub = this.aXYSYCVY.yxejkub();
                final W7Cnq5 w7Cnq5 = this.aXYSYCVY;
                handlerYxejkub.post(new Runnable() { // from class: G7.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.MY3jR.osx7Pl0E(w7Cnq5, this);
                    }
                });
            }
        }
    }

    public W7Cnq5(Activity activity, H7.MY3jR listener, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.aXYSYCVY = activity;
        this.eLbhX59K = listener;
        this.zDWsfFRp = z10;
        this.ivfTYNl = new ReentrantLock();
        this.osx7Pl0E = new ConcurrentHashMap();
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: G7.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.uYRSwDm();
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: G7.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.uTIfLNK0(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: G7.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.rtsRj();
            }
        });
        if (z10) {
            jAM6dcNA();
        }
    }

    public static final Handler rtsRj() {
        return new Handler(Looper.getMainLooper());
    }

    public static final Handler uTIfLNK0(W7Cnq5 w7Cnq5) {
        return new Handler(w7Cnq5.mTWLV().getLooper());
    }

    public static final HandlerThread uYRSwDm() {
        HandlerThread handlerThread = new HandlerThread("PaytmJankStats");
        handlerThread.start();
        return handlerThread;
    }

    @Override // E7.MY3jR
    public E7.MY3jR.RFQ3AA8 aXYSYCVY(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new MY3jR(this, name);
    }

    @Override // E7.MY3jR
    public void eszJ2B0a() {
        yxejkub().removeCallbacksAndMessages(null);
        rJCQt16().removeCallbacksAndMessages(null);
        ReentrantLock reentrantLock = this.ivfTYNl;
        reentrantLock.lock();
        try {
            JQAVH jqavh = this.dUI84;
            if (jqavh != null) {
                jqavh.ivfTYNl();
            }
            this.dUI84 = null;
            this.osx7Pl0E.clear();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            mTWLV().quitSafely();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void jAM6dcNA() {
        ReentrantLock reentrantLock = this.ivfTYNl;
        reentrantLock.lock();
        try {
            if (this.dUI84 == null) {
                JQAVH jqavh = new JQAVH();
                jqavh.eszJ2B0a(this.aXYSYCVY);
                this.dUI84 = jqavh;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final HandlerThread mTWLV() {
        return (HandlerThread) this.oZ7qYn.getValue();
    }

    public final Handler rJCQt16() {
        return (Handler) this.zPJpxWz.getValue();
    }

    public final Handler yxejkub() {
        return (Handler) this.rjljd6i.getValue();
    }
}
