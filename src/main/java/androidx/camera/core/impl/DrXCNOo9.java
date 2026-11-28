package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DrXCNOo9 implements ctc37xy.MY3jR.InterfaceC1306MY3jR {
    public final Object aXYSYCVY;
    public int eLbhX59K;
    public final StringBuilder eszJ2B0a = new StringBuilder();
    public final Map ivfTYNl;
    public int osx7Pl0E;
    public final ctc37xy.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Executor aXYSYCVY;
        public final AAnYcst eLbhX59K;
        public QChIE25g.MY3jR eszJ2B0a;
        public final RFQ3AA8 zDWsfFRp;

        public MY3jR(QChIE25g.MY3jR mY3jR, Executor executor, AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = executor;
            this.eLbhX59K = aAnYcst;
            this.zDWsfFRp = rfq3aa8;
        }

        public void aXYSYCVY() {
            try {
                Executor executor = this.aXYSYCVY;
                final AAnYcst aAnYcst = this.eLbhX59K;
                Objects.requireNonNull(aAnYcst);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.ZnYtB8l
                    @Override // java.lang.Runnable
                    public final void run() {
                        aAnYcst.eszJ2B0a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                nuw20tz.BcXKTU.zDWsfFRp("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        public void eLbhX59K() {
            try {
                Executor executor = this.aXYSYCVY;
                final RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
                Objects.requireNonNull(rfq3aa8);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.VX4rr
                    @Override // java.lang.Runnable
                    public final void run() {
                        rfq3aa8.eszJ2B0a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                nuw20tz.BcXKTU.zDWsfFRp("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        public QChIE25g.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public QChIE25g.MY3jR zDWsfFRp(QChIE25g.MY3jR mY3jR) {
            QChIE25g.MY3jR mY3jR2 = this.eszJ2B0a;
            this.eszJ2B0a = mY3jR;
            return mY3jR2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface RFQ3AA8 {
        void eszJ2B0a();
    }

    public DrXCNOo9(ctc37xy.MY3jR mY3jR, int i10) {
        Object obj = new Object();
        this.aXYSYCVY = obj;
        this.ivfTYNl = new HashMap();
        this.eLbhX59K = i10;
        synchronized (obj) {
            this.zDWsfFRp = mY3jR;
            this.osx7Pl0E = this.eLbhX59K;
        }
    }

    public static void oZ7qYn(nuw20tz.Bv3FS bv3FS, QChIE25g.MY3jR mY3jR) {
        if (zsspz4.MY3jR.oZ7qYn()) {
            zsspz4.MY3jR.zPJpxWz("CX:State[" + bv3FS + "]", mY3jR.ordinal());
        }
    }

    public static boolean zDWsfFRp(QChIE25g.MY3jR mY3jR) {
        return mY3jR != null && mY3jR.holdsCameraSlot();
    }

    public final MY3jR aXYSYCVY(String str) {
        for (nuw20tz.Bv3FS bv3FS : this.ivfTYNl.keySet()) {
            if (str.equals(((UjGBKKw) bv3FS.aXYSYCVY()).ivfTYNl())) {
                return (MY3jR) this.ivfTYNl.get(bv3FS);
            }
        }
        return null;
    }

    public void dUI84(nuw20tz.Bv3FS bv3FS, Executor executor, AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        synchronized (this.aXYSYCVY) {
            wodoxfe.HicDZW.zPJpxWz(!this.ivfTYNl.containsKey(bv3FS), "Camera is already registered: " + bv3FS);
            this.ivfTYNl.put(bv3FS, new MY3jR(null, executor, aAnYcst, rfq3aa8));
        }
    }

    public boolean eLbhX59K() {
        synchronized (this.aXYSYCVY) {
            try {
                Iterator it2 = this.ivfTYNl.entrySet().iterator();
                while (it2.hasNext()) {
                    if (((MY3jR) ((Map.Entry) it2.next()).getValue()).eszJ2B0a() == QChIE25g.MY3jR.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ctc37xy.MY3jR.InterfaceC1306MY3jR
    public void eszJ2B0a(int i10, int i11) {
        synchronized (this.aXYSYCVY) {
            boolean z10 = true;
            this.eLbhX59K = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                osx7Pl0E();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public void ivfTYNl(nuw20tz.Bv3FS bv3FS, QChIE25g.MY3jR mY3jR, boolean z10) {
        MY3jR mY3jRAXYSYCVY;
        synchronized (this.aXYSYCVY) {
            try {
                int i10 = this.osx7Pl0E;
                if ((mY3jR == QChIE25g.MY3jR.RELEASED ? qLLw0g(bv3FS) : q1ORKN(bv3FS, mY3jR)) == mY3jR) {
                    return;
                }
                HashMap map = null;
                if (this.zDWsfFRp.dUI84() == 2 && mY3jR == QChIE25g.MY3jR.CONFIGURED) {
                    String strOsx7Pl0E = this.zDWsfFRp.osx7Pl0E(((UjGBKKw) bv3FS.aXYSYCVY()).ivfTYNl());
                    if (strOsx7Pl0E != null) {
                        mY3jRAXYSYCVY = aXYSYCVY(strOsx7Pl0E);
                    } else {
                        mY3jRAXYSYCVY = null;
                    }
                } else {
                    mY3jRAXYSYCVY = null;
                }
                if (i10 < 1 && this.osx7Pl0E > 0) {
                    map = new HashMap();
                    for (Map.Entry entry : this.ivfTYNl.entrySet()) {
                        if (((MY3jR) entry.getValue()).eszJ2B0a() == QChIE25g.MY3jR.PENDING_OPEN) {
                            map.put((nuw20tz.Bv3FS) entry.getKey(), (MY3jR) entry.getValue());
                        }
                    }
                } else if (mY3jR == QChIE25g.MY3jR.PENDING_OPEN && this.osx7Pl0E > 0) {
                    map = new HashMap();
                    map.put(bv3FS, (MY3jR) this.ivfTYNl.get(bv3FS));
                }
                if (map != null && !z10) {
                    map.remove(bv3FS);
                }
                if (map != null) {
                    Iterator it2 = map.values().iterator();
                    while (it2.hasNext()) {
                        ((MY3jR) it2.next()).eLbhX59K();
                    }
                }
                if (mY3jRAXYSYCVY != null) {
                    mY3jRAXYSYCVY.aXYSYCVY();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void osx7Pl0E() {
        if (nuw20tz.BcXKTU.osx7Pl0E("CameraStateRegistry")) {
            this.eszJ2B0a.setLength(0);
            this.eszJ2B0a.append("Recalculating open cameras:\n");
            this.eszJ2B0a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.eszJ2B0a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry entry : this.ivfTYNl.entrySet()) {
            if (nuw20tz.BcXKTU.osx7Pl0E("CameraStateRegistry")) {
                this.eszJ2B0a.append(String.format(Locale.US, "%-45s%-22s\n", ((nuw20tz.Bv3FS) entry.getKey()).toString(), ((MY3jR) entry.getValue()).eszJ2B0a() != null ? ((MY3jR) entry.getValue()).eszJ2B0a().toString() : "UNKNOWN"));
            }
            if (zDWsfFRp(((MY3jR) entry.getValue()).eszJ2B0a())) {
                i10++;
            }
        }
        if (nuw20tz.BcXKTU.osx7Pl0E("CameraStateRegistry")) {
            this.eszJ2B0a.append("-------------------------------------------------------------------\n");
            this.eszJ2B0a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.eLbhX59K)));
            nuw20tz.BcXKTU.eszJ2B0a("CameraStateRegistry", this.eszJ2B0a.toString());
        }
        this.osx7Pl0E = Math.max(this.eLbhX59K - i10, 0);
    }

    public final QChIE25g.MY3jR q1ORKN(nuw20tz.Bv3FS bv3FS, QChIE25g.MY3jR mY3jR) {
        QChIE25g.MY3jR mY3jRZDWsfFRp = ((MY3jR) wodoxfe.HicDZW.oZ7qYn((MY3jR) this.ivfTYNl.get(bv3FS), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).zDWsfFRp(mY3jR);
        QChIE25g.MY3jR mY3jR2 = QChIE25g.MY3jR.OPENING;
        if (mY3jR == mY3jR2) {
            wodoxfe.HicDZW.zPJpxWz(zDWsfFRp(mY3jR) || mY3jRZDWsfFRp == mY3jR2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (mY3jRZDWsfFRp != mY3jR) {
            oZ7qYn(bv3FS, mY3jR);
            osx7Pl0E();
        }
        return mY3jRZDWsfFRp;
    }

    public final QChIE25g.MY3jR qLLw0g(nuw20tz.Bv3FS bv3FS) {
        MY3jR mY3jR = (MY3jR) this.ivfTYNl.remove(bv3FS);
        if (mY3jR == null) {
            return null;
        }
        osx7Pl0E();
        return mY3jR.eszJ2B0a();
    }

    public boolean rjljd6i(nuw20tz.Bv3FS bv3FS) {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            try {
                MY3jR mY3jR = (MY3jR) wodoxfe.HicDZW.oZ7qYn((MY3jR) this.ivfTYNl.get(bv3FS), "Camera must first be registered with registerCamera()");
                z10 = false;
                if (nuw20tz.BcXKTU.osx7Pl0E("CameraStateRegistry")) {
                    this.eszJ2B0a.setLength(0);
                    this.eszJ2B0a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", bv3FS, Integer.valueOf(this.osx7Pl0E), Boolean.valueOf(zDWsfFRp(mY3jR.eszJ2B0a())), mY3jR.eszJ2B0a()));
                }
                if (this.osx7Pl0E > 0 || zDWsfFRp(mY3jR.eszJ2B0a())) {
                    QChIE25g.MY3jR mY3jR2 = QChIE25g.MY3jR.OPENING;
                    mY3jR.zDWsfFRp(mY3jR2);
                    oZ7qYn(bv3FS, mY3jR2);
                    z10 = true;
                }
                if (nuw20tz.BcXKTU.osx7Pl0E("CameraStateRegistry")) {
                    this.eszJ2B0a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    nuw20tz.BcXKTU.eszJ2B0a("CameraStateRegistry", this.eszJ2B0a.toString());
                }
                if (z10) {
                    osx7Pl0E();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public boolean zPJpxWz(String str, String str2) {
        synchronized (this.aXYSYCVY) {
            try {
                boolean z10 = true;
                if (this.zDWsfFRp.dUI84() != 2) {
                    return true;
                }
                MY3jR mY3jRAXYSYCVY = aXYSYCVY(str);
                QChIE25g.MY3jR mY3jREszJ2B0a = mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.eszJ2B0a() : null;
                MY3jR mY3jRAXYSYCVY2 = str2 != null ? aXYSYCVY(str2) : null;
                QChIE25g.MY3jR mY3jREszJ2B0a2 = mY3jRAXYSYCVY2 != null ? mY3jRAXYSYCVY2.eszJ2B0a() : null;
                QChIE25g.MY3jR mY3jR = QChIE25g.MY3jR.OPEN;
                boolean z11 = mY3jR.equals(mY3jREszJ2B0a) || QChIE25g.MY3jR.CONFIGURED.equals(mY3jREszJ2B0a);
                boolean z12 = mY3jR.equals(mY3jREszJ2B0a2) || QChIE25g.MY3jR.CONFIGURED.equals(mY3jREszJ2B0a2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
