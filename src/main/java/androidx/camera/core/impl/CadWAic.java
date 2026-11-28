package androidx.camera.core.impl;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CadWAic implements Sk4GIh {
    public androidx.lifecycle.RNKsLmd eLbhX59K;
    public final androidx.lifecycle.AfGFIA eszJ2B0a = new androidx.lifecycle.AfGFIA();
    public final Map aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Throwable aXYSYCVY;
        public final Object eszJ2B0a;

        public MY3jR(Object obj, Throwable th2) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = th2;
        }

        public static MY3jR aXYSYCVY(Object obj) {
            return new MY3jR(obj, null);
        }

        public Throwable eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean eszJ2B0a() {
            return this.aXYSYCVY == null;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (eszJ2B0a()) {
                str = "Value: " + this.eszJ2B0a;
            } else {
                str = "Error: " + this.aXYSYCVY;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }

        public Object zDWsfFRp() {
            if (eszJ2B0a()) {
                return this.eszJ2B0a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }
    }

    public static /* synthetic */ void dUI84(final CadWAic cadWAic) {
        if (cadWAic.eLbhX59K == null) {
            cadWAic.eLbhX59K = new androidx.lifecycle.RNKsLmd() { // from class: androidx.camera.core.impl.FOuNY
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CadWAic.eszJ2B0a(this.njNibPNp, (CadWAic.MY3jR) obj);
                }
            };
        }
        cadWAic.eszJ2B0a.observeForever(cadWAic.eLbhX59K);
    }

    public static /* synthetic */ void eszJ2B0a(CadWAic cadWAic, final MY3jR mY3jR) {
        HashMap map;
        synchronized (cadWAic.aXYSYCVY) {
            map = new HashMap(cadWAic.aXYSYCVY);
        }
        for (final Map.Entry entry : map.entrySet()) {
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: androidx.camera.core.impl.C7hy1o
                @Override // java.lang.Runnable
                public final void run() {
                    CadWAic.ivfTYNl(entry, mY3jR);
                }
            });
        }
    }

    public static /* synthetic */ void ivfTYNl(Map.Entry entry, MY3jR mY3jR) {
        Sk4GIh.MY3jR mY3jR2 = (Sk4GIh.MY3jR) entry.getKey();
        if (mY3jR.eszJ2B0a()) {
            mY3jR2.eszJ2B0a(mY3jR.zDWsfFRp());
        } else {
            wodoxfe.HicDZW.dUI84(mY3jR.eLbhX59K());
            mY3jR2.onError(mY3jR.eLbhX59K());
        }
    }

    public static /* synthetic */ void oZ7qYn(CadWAic cadWAic) {
        androidx.lifecycle.RNKsLmd rNKsLmd = cadWAic.eLbhX59K;
        if (rNKsLmd != null) {
            cadWAic.eszJ2B0a.removeObserver(rNKsLmd);
        }
    }

    public static /* synthetic */ Object osx7Pl0E(final CadWAic cadWAic, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        cadWAic.getClass();
        dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: androidx.camera.core.impl.EfnyevO
            @Override // java.lang.Runnable
            public final void run() {
                CadWAic.zPJpxWz(this.njNibPNp, mY3jR);
            }
        });
        return cadWAic + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    public static /* synthetic */ void rjljd6i(CadWAic cadWAic, Sk4GIh.MY3jR mY3jR) {
        MY3jR mY3jR2 = (MY3jR) cadWAic.eszJ2B0a.getValue();
        if (mY3jR2 == null) {
            return;
        }
        if (mY3jR2.eszJ2B0a()) {
            mY3jR.eszJ2B0a(mY3jR2.zDWsfFRp());
        } else {
            wodoxfe.HicDZW.dUI84(mY3jR2.eLbhX59K());
            mY3jR.onError(mY3jR2.eLbhX59K());
        }
    }

    public static /* synthetic */ void zPJpxWz(CadWAic cadWAic, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        MY3jR mY3jR2 = (MY3jR) cadWAic.eszJ2B0a.getValue();
        if (mY3jR2 == null) {
            mY3jR.osx7Pl0E(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (mY3jR2.eszJ2B0a()) {
            mY3jR.eLbhX59K(mY3jR2.zDWsfFRp());
        } else {
            wodoxfe.HicDZW.dUI84(mY3jR2.eLbhX59K());
            mY3jR.osx7Pl0E(mY3jR2.eLbhX59K());
        }
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public kh5243.N1vNRFSd aXYSYCVY() {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.core.impl.XaeRKn
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return CadWAic.osx7Pl0E(this.eszJ2B0a, mY3jR);
            }
        });
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void eLbhX59K(Executor executor, final Sk4GIh.MY3jR mY3jR) {
        synchronized (this.aXYSYCVY) {
            try {
                boolean zIsEmpty = this.aXYSYCVY.isEmpty();
                this.aXYSYCVY.put(mY3jR, executor);
                if (zIsEmpty) {
                    q1ORKN();
                } else {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.impl.MNBnd
                        @Override // java.lang.Runnable
                        public final void run() {
                            CadWAic.rjljd6i(this.njNibPNp, mY3jR);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q1ORKN() {
        dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: androidx.camera.core.impl.GJpNs6
            @Override // java.lang.Runnable
            public final void run() {
                CadWAic.dUI84(this.njNibPNp);
            }
        });
    }

    public final void qLLw0g() {
        dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: androidx.camera.core.impl.F2eIDhA8
            @Override // java.lang.Runnable
            public final void run() {
                CadWAic.oZ7qYn(this.njNibPNp);
            }
        });
    }

    public void uTIfLNK0(Object obj) {
        this.eszJ2B0a.postValue(MY3jR.aXYSYCVY(obj));
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void zDWsfFRp(Sk4GIh.MY3jR mY3jR) {
        synchronized (this.aXYSYCVY) {
            try {
                this.aXYSYCVY.remove(mY3jR);
                if (this.aXYSYCVY.isEmpty()) {
                    qLLw0g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
