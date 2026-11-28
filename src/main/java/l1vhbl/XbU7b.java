package l1vhbl;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import xpdab8y.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements VVpVRy {
    public static final int[] uYRSwDm = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
    public static final MY3jR yxejkub = new MY3jR();
    public boolean aXYSYCVY;
    public int dUI84;
    public boolean eLbhX59K;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int q1ORKN;
    public int rjljd6i;
    public int zDWsfFRp;
    public int zPJpxWz;
    public int qLLw0g = 1;
    public int uTIfLNK0 = 112800;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Constructor aXYSYCVY;
        public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);

        public final Constructor aXYSYCVY() {
            synchronized (this.eszJ2B0a) {
                if (this.eszJ2B0a.get()) {
                    return this.aXYSYCVY;
                }
                try {
                    if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                        this.aXYSYCVY = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(GU39Hcg.class).getConstructor(Integer.TYPE);
                    }
                } catch (ClassNotFoundException unused) {
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating FLAC extension", e10);
                }
                this.eszJ2B0a.set(true);
                return this.aXYSYCVY;
            }
        }

        public GU39Hcg eszJ2B0a(int i10) {
            Constructor constructorAXYSYCVY = aXYSYCVY();
            if (constructorAXYSYCVY == null) {
                return null;
            }
            try {
                return (GU39Hcg) constructorAXYSYCVY.newInstance(Integer.valueOf(i10));
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e10);
            }
        }
    }

    @Override // l1vhbl.VVpVRy
    public synchronized GU39Hcg[] aXYSYCVY() {
        return eszJ2B0a(Uri.EMPTY, new HashMap());
    }

    @Override // l1vhbl.VVpVRy
    public synchronized GU39Hcg[] eszJ2B0a(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(14);
            int iAXYSYCVY = t3jmd7k.Bv3FS.aXYSYCVY(map);
            if (iAXYSYCVY != -1) {
                zDWsfFRp(iAXYSYCVY, arrayList);
            }
            int iELbhX59K = t3jmd7k.Bv3FS.eLbhX59K(uri);
            if (iELbhX59K != -1 && iELbhX59K != iAXYSYCVY) {
                zDWsfFRp(iELbhX59K, arrayList);
            }
            for (int i10 : uYRSwDm) {
                if (i10 != iAXYSYCVY && i10 != iELbhX59K) {
                    zDWsfFRp(i10, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (GU39Hcg[]) arrayList.toArray(new GU39Hcg[arrayList.size()]);
    }

    public final void zDWsfFRp(int i10, List list) {
        switch (i10) {
            case 0:
                list.add(new xpdab8y.AAnYcst());
                break;
            case 1:
                list.add(new xpdab8y.N1vNRFSd());
                break;
            case 2:
                list.add(new xpdab8y.GU39Hcg((this.eLbhX59K ? 2 : 0) | ((this.zDWsfFRp | (this.aXYSYCVY ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new m98wt.AAnYcst((this.eLbhX59K ? 2 : 0) | this.ivfTYNl | (this.aXYSYCVY ? 1 : 0)));
                break;
            case 4:
                GU39Hcg gU39HcgEszJ2B0a = yxejkub.eszJ2B0a(this.osx7Pl0E);
                if (gU39HcgEszJ2B0a == null) {
                    list.add(new w29v20.LNd998w(this.osx7Pl0E));
                } else {
                    list.add(gU39HcgEszJ2B0a);
                }
                break;
            case 5:
                list.add(new cnsuy.RFQ3AA8());
                break;
            case 6:
                list.add(new je585.N1vNRFSd(this.dUI84));
                break;
            case 7:
                list.add(new j5fm6f.XbU7b((this.eLbhX59K ? 2 : 0) | this.zPJpxWz | (this.aXYSYCVY ? 1 : 0)));
                break;
            case 8:
                list.add(new twssb0.W7Cnq5(this.rjljd6i));
                list.add(new twssb0.Lx1jI(this.oZ7qYn));
                break;
            case 9:
                list.add(new byve9e8.LNd998w());
                break;
            case 10:
                list.add(new xpdab8y.IMpOqqn());
                break;
            case 11:
                list.add(new Qq2TyU2J(this.qLLw0g, this.q1ORKN, this.uTIfLNK0));
                break;
            case 12:
                list.add(new q7msg.AAnYcst());
                break;
            case 14:
                list.add(new u60zgr.MY3jR());
                break;
        }
    }
}
