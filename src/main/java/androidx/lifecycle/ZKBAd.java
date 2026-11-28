package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZKBAd {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private j8gbpy.AAnYcst mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends LNd998w {
        public AAnYcst(RNKsLmd rNKsLmd) {
            super(rNKsLmd);
        }

        @Override // androidx.lifecycle.ZKBAd.LNd998w
        public boolean zDWsfFRp() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (ZKBAd.this.mDataLock) {
                obj = ZKBAd.this.mPendingData;
                ZKBAd.this.mPendingData = ZKBAd.NOT_SET;
            }
            ZKBAd.this.setValue(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends LNd998w implements XR9Xco {
        public final RkdvoZ xINpNt2d;

        public RFQ3AA8(RkdvoZ rkdvoZ, RNKsLmd rNKsLmd) {
            super(rNKsLmd);
            this.xINpNt2d = rkdvoZ;
        }

        @Override // androidx.lifecycle.ZKBAd.LNd998w
        public void aXYSYCVY() {
            this.xINpNt2d.getLifecycle().zDWsfFRp(this);
        }

        @Override // androidx.lifecycle.ZKBAd.LNd998w
        public boolean eLbhX59K(RkdvoZ rkdvoZ) {
            return this.xINpNt2d == rkdvoZ;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
            VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = this.xINpNt2d.getLifecycle().aXYSYCVY();
            if (aAnYcstAXYSYCVY == VI3TfJlk.AAnYcst.DESTROYED) {
                ZKBAd.this.removeObserver(this.njNibPNp);
                return;
            }
            VI3TfJlk.AAnYcst aAnYcst = null;
            while (aAnYcst != aAnYcstAXYSYCVY) {
                eszJ2B0a(zDWsfFRp());
                aAnYcst = aAnYcstAXYSYCVY;
                aAnYcstAXYSYCVY = this.xINpNt2d.getLifecycle().aXYSYCVY();
            }
        }

        @Override // androidx.lifecycle.ZKBAd.LNd998w
        public boolean zDWsfFRp() {
            return this.xINpNt2d.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED);
        }
    }

    public ZKBAd(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new j8gbpy.AAnYcst();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new MY3jR();
        this.mData = obj;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        if (tggxc6x.MY3jR.osx7Pl0E().eLbhX59K()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public final void aXYSYCVY(LNd998w lNd998w) {
        if (lNd998w.vo5p9AUA) {
            if (!lNd998w.zDWsfFRp()) {
                lNd998w.eszJ2B0a(false);
                return;
            }
            int i10 = lNd998w.gmzPK;
            int i11 = this.mVersion;
            if (i10 >= i11) {
                return;
            }
            lNd998w.gmzPK = i11;
            lNd998w.njNibPNp.onChanged(this.mData);
        }
    }

    public void changeActiveCounter(int i10) {
        int i11 = this.mActiveCount;
        this.mActiveCount = i10 + i11;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i12 = this.mActiveCount;
                if (i11 == i12) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    onActive();
                } else if (z11) {
                    onInactive();
                }
                i11 = i12;
            } catch (Throwable th2) {
                this.mChangingActiveState = false;
                throw th2;
            }
        }
    }

    public void dispatchingValue(androidx.lifecycle.ZKBAd.LNd998w lNd998w) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (lNd998w != null) {
                aXYSYCVY(lNd998w);
                lNd998w = null;
            } else {
                j8gbpy.AAnYcst.LNd998w lNd998wZDWsfFRp = this.mObservers.zDWsfFRp();
                while (lNd998wZDWsfFRp.hasNext()) {
                    aXYSYCVY((LNd998w) ((Map.Entry) lNd998wZDWsfFRp.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.size() > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(RkdvoZ rkdvoZ, RNKsLmd rNKsLmd) {
        assertMainThread("observe");
        if (rkdvoZ.getLifecycle().aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
            return;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(rkdvoZ, rNKsLmd);
        LNd998w lNd998w = (LNd998w) this.mObservers.qLLw0g(rNKsLmd, rfq3aa8);
        if (lNd998w != null && !lNd998w.eLbhX59K(rkdvoZ)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (lNd998w != null) {
            return;
        }
        rkdvoZ.getLifecycle().eszJ2B0a(rfq3aa8);
    }

    public void observeForever(RNKsLmd rNKsLmd) {
        assertMainThread("observeForever");
        AAnYcst aAnYcst = new AAnYcst(rNKsLmd);
        LNd998w lNd998w = (LNd998w) this.mObservers.qLLw0g(rNKsLmd, aAnYcst);
        if (lNd998w instanceof RFQ3AA8) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (lNd998w != null) {
            return;
        }
        aAnYcst.eszJ2B0a(true);
    }

    public void postValue(Object obj) {
        boolean z10;
        synchronized (this.mDataLock) {
            z10 = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z10) {
            tggxc6x.MY3jR.osx7Pl0E().zDWsfFRp(this.mPostValueRunnable);
        }
    }

    public void removeObserver(RNKsLmd rNKsLmd) {
        assertMainThread("removeObserver");
        LNd998w lNd998w = (LNd998w) this.mObservers.q1ORKN(rNKsLmd);
        if (lNd998w == null) {
            return;
        }
        lNd998w.aXYSYCVY();
        lNd998w.eszJ2B0a(false);
    }

    public void removeObservers(RkdvoZ rkdvoZ) {
        assertMainThread("removeObservers");
        for (Map.Entry entry : this.mObservers) {
            if (((LNd998w) entry.getValue()).eLbhX59K(rkdvoZ)) {
                removeObserver((RNKsLmd) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public ZKBAd() {
        this.mDataLock = new Object();
        this.mObservers = new j8gbpy.AAnYcst();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new MY3jR();
        this.mData = obj;
        this.mVersion = -1;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class LNd998w {
        public int gmzPK = -1;
        public final RNKsLmd njNibPNp;
        public boolean vo5p9AUA;

        public LNd998w(RNKsLmd rNKsLmd) {
            this.njNibPNp = rNKsLmd;
        }

        public boolean eLbhX59K(RkdvoZ rkdvoZ) {
            return false;
        }

        public void eszJ2B0a(boolean z10) {
            if (z10 == this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = z10;
            ZKBAd.this.changeActiveCounter(z10 ? 1 : -1);
            if (this.vo5p9AUA) {
                ZKBAd.this.dispatchingValue(this);
            }
        }

        public abstract boolean zDWsfFRp();

        public void aXYSYCVY() {
        }
    }

    public void onActive() {
    }

    public void onInactive() {
    }
}
