package p727y;

import C.W7Cnq5;
import androidx.camera.view.H8UuVVi;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p669w.HicDZW;
import p698x.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F {
    public final XbU7b aXYSYCVY;
    public String eLbhX59K;
    public final XbU7b eszJ2B0a;
    public final MY3jR zDWsfFRp = new MY3jR(false);
    public final MY3jR ivfTYNl = new MY3jR(true);
    public final JQAVH osx7Pl0E = new JQAVH(128);
    public final AtomicMarkableReference dUI84 = new AtomicMarkableReference(null, false);

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public final AtomicReference aXYSYCVY = new AtomicReference(null);
        public final boolean eLbhX59K;
        public final AtomicMarkableReference eszJ2B0a;

        public MY3jR(boolean z10) {
            this.eLbhX59K = z10;
            this.eszJ2B0a = new AtomicMarkableReference(new LNd998w(64, z10 ? 8192 : RedirectTrail.MAX_SERIALIZED_LEN), false);
        }

        public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR) throws Throwable {
            mY3jR.aXYSYCVY.set(null);
            mY3jR.zDWsfFRp();
        }

        public Map aXYSYCVY() {
            return ((LNd998w) this.eszJ2B0a.getReference()).eszJ2B0a();
        }

        public final void eLbhX59K() {
            Runnable runnable = new Runnable() { // from class: y.SFMiYa
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    U080F.MY3jR.eszJ2B0a(this.njNibPNp);
                }
            };
            if (H8UuVVi.eszJ2B0a(this.aXYSYCVY, null, runnable)) {
                U080F.this.aXYSYCVY.aXYSYCVY.zDWsfFRp(runnable);
            }
        }

        public boolean ivfTYNl(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((LNd998w) this.eszJ2B0a.getReference()).zDWsfFRp(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.eszJ2B0a;
                    atomicMarkableReference.set((LNd998w) atomicMarkableReference.getReference(), true);
                    eLbhX59K();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void zDWsfFRp() throws Throwable {
            Map mapEszJ2B0a;
            synchronized (this) {
                try {
                    if (this.eszJ2B0a.isMarked()) {
                        mapEszJ2B0a = ((LNd998w) this.eszJ2B0a.getReference()).eszJ2B0a();
                        AtomicMarkableReference atomicMarkableReference = this.eszJ2B0a;
                        atomicMarkableReference.set((LNd998w) atomicMarkableReference.getReference(), false);
                    } else {
                        mapEszJ2B0a = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (mapEszJ2B0a != null) {
                U080F.this.eszJ2B0a.rJCQt16(U080F.this.eLbhX59K, mapEszJ2B0a, this.eLbhX59K);
            }
        }
    }

    public U080F(String str, W7Cnq5 w7Cnq5, XbU7b xbU7b) {
        this.eLbhX59K = str;
        this.eszJ2B0a = new XbU7b(w7Cnq5);
        this.aXYSYCVY = xbU7b;
    }

    public static /* synthetic */ void eLbhX59K(U080F u080f, String str, Map map, List list) throws Throwable {
        if (u080f.zPJpxWz() != null) {
            u080f.eszJ2B0a.rtsRj(str, u080f.zPJpxWz());
        }
        if (!map.isEmpty()) {
            u080f.eszJ2B0a.mTWLV(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        u080f.eszJ2B0a.jAM6dcNA(str, list);
    }

    public static String q1ORKN(String str, W7Cnq5 w7Cnq5) {
        return new XbU7b(w7Cnq5).qLLw0g(str);
    }

    public static U080F qLLw0g(String str, W7Cnq5 w7Cnq5, XbU7b xbU7b) {
        XbU7b xbU7b2 = new XbU7b(w7Cnq5);
        U080F u080f = new U080F(str, w7Cnq5, xbU7b);
        ((LNd998w) u080f.zDWsfFRp.eszJ2B0a.getReference()).ivfTYNl(xbU7b2.rjljd6i(str, false));
        ((LNd998w) u080f.ivfTYNl.eszJ2B0a.getReference()).ivfTYNl(xbU7b2.rjljd6i(str, true));
        u080f.dUI84.set(xbU7b2.qLLw0g(str), false);
        u080f.osx7Pl0E.eLbhX59K(xbU7b2.zPJpxWz(str));
        return u080f;
    }

    public Map dUI84() {
        return this.zDWsfFRp.aXYSYCVY();
    }

    public boolean jAM6dcNA(List list) {
        synchronized (this.osx7Pl0E) {
            try {
                if (!this.osx7Pl0E.eLbhX59K(list)) {
                    return false;
                }
                final List listAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
                this.aXYSYCVY.aXYSYCVY.zDWsfFRp(new Runnable() { // from class: y.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        U080F u080f = this.njNibPNp;
                        u080f.eszJ2B0a.jAM6dcNA(u080f.eLbhX59K, listAXYSYCVY);
                    }
                });
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void mTWLV(final String str) {
        synchronized (this.eLbhX59K) {
            this.eLbhX59K = str;
            final Map mapAXYSYCVY = this.zDWsfFRp.aXYSYCVY();
            final List listAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
            this.aXYSYCVY.aXYSYCVY.zDWsfFRp(new Runnable() { // from class: y.Lx1jI
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    U080F.eLbhX59K(this.njNibPNp, str, mapAXYSYCVY, listAXYSYCVY);
                }
            });
        }
    }

    public Map oZ7qYn() {
        return this.ivfTYNl.aXYSYCVY();
    }

    public void rJCQt16(String str) {
        String strELbhX59K = LNd998w.eLbhX59K(str, RedirectTrail.MAX_SERIALIZED_LEN);
        synchronized (this.dUI84) {
            try {
                if (HicDZW.eImdmIyv(strELbhX59K, (String) this.dUI84.getReference())) {
                    return;
                }
                this.dUI84.set(strELbhX59K, true);
                this.aXYSYCVY.aXYSYCVY.zDWsfFRp(new Runnable() { // from class: y.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.njNibPNp.uTIfLNK0();
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List rjljd6i() {
        return this.osx7Pl0E.eszJ2B0a();
    }

    public final void uTIfLNK0() throws Throwable {
        boolean z10;
        String strZPJpxWz;
        synchronized (this.dUI84) {
            try {
                z10 = false;
                if (this.dUI84.isMarked()) {
                    strZPJpxWz = zPJpxWz();
                    this.dUI84.set(strZPJpxWz, false);
                    z10 = true;
                } else {
                    strZPJpxWz = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            this.eszJ2B0a.rtsRj(this.eLbhX59K, strZPJpxWz);
        }
    }

    public boolean uYRSwDm(String str, String str2) {
        return this.zDWsfFRp.ivfTYNl(str, str2);
    }

    public boolean yxejkub(String str, String str2) {
        return this.ivfTYNl.ivfTYNl(str, str2);
    }

    public String zPJpxWz() {
        return (String) this.dUI84.getReference();
    }
}
