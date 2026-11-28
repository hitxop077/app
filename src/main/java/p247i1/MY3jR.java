package p247i1;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p095d1.HicDZW;
import p095d1.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final p124e1.AAnYcst aXYSYCVY;
    public final p095d1.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final NUIvmoc aXYSYCVY;
        public final int eLbhX59K;
        public final NUIvmoc eszJ2B0a;

        public NUIvmoc aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public int eLbhX59K() {
            return this.eLbhX59K;
        }

        public NUIvmoc eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return this.eszJ2B0a + "/" + this.aXYSYCVY + '/' + this.eLbhX59K;
        }

        public AAnYcst(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, int i10) {
            this.eszJ2B0a = nUIvmoc;
            this.aXYSYCVY = nUIvmoc2;
            this.eLbhX59K = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Serializable, Comparator {
        private RFQ3AA8() {
        }

        @Override // java.util.Comparator
        public int compare(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
            return aAnYcst.eLbhX59K() - aAnYcst2.eLbhX59K();
        }
    }

    public MY3jR(p095d1.AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = new p124e1.AAnYcst(aAnYcst);
    }

    public static p095d1.AAnYcst dUI84(p095d1.AAnYcst aAnYcst, NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4, int i10, int i11) {
        float f10 = i10 - 0.5f;
        float f11 = i11 - 0.5f;
        return HicDZW.aXYSYCVY().eLbhX59K(aAnYcst, i10, i11, 0.5f, 0.5f, f10, 0.5f, f10, f11, 0.5f, f11, nUIvmoc.eLbhX59K(), nUIvmoc.zDWsfFRp(), nUIvmoc4.eLbhX59K(), nUIvmoc4.zDWsfFRp(), nUIvmoc3.eLbhX59K(), nUIvmoc3.zDWsfFRp(), nUIvmoc2.eLbhX59K(), nUIvmoc2.zDWsfFRp());
    }

    public static void ivfTYNl(Map map, NUIvmoc nUIvmoc) {
        Integer num = (Integer) map.get(nUIvmoc);
        map.put(nUIvmoc, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public static int zDWsfFRp(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        return p124e1.MY3jR.eLbhX59K(NUIvmoc.aXYSYCVY(nUIvmoc, nUIvmoc2));
    }

    public final NUIvmoc aXYSYCVY(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4, int i10, int i11) {
        float fZDWsfFRp = zDWsfFRp(nUIvmoc, nUIvmoc2) / i10;
        float fZDWsfFRp2 = zDWsfFRp(nUIvmoc3, nUIvmoc4);
        NUIvmoc nUIvmoc5 = new NUIvmoc(nUIvmoc4.eLbhX59K() + (((nUIvmoc4.eLbhX59K() - nUIvmoc3.eLbhX59K()) / fZDWsfFRp2) * fZDWsfFRp), nUIvmoc4.zDWsfFRp() + (fZDWsfFRp * ((nUIvmoc4.zDWsfFRp() - nUIvmoc3.zDWsfFRp()) / fZDWsfFRp2)));
        float fZDWsfFRp3 = zDWsfFRp(nUIvmoc, nUIvmoc3) / i11;
        float fZDWsfFRp4 = zDWsfFRp(nUIvmoc2, nUIvmoc4);
        NUIvmoc nUIvmoc6 = new NUIvmoc(nUIvmoc4.eLbhX59K() + (((nUIvmoc4.eLbhX59K() - nUIvmoc2.eLbhX59K()) / fZDWsfFRp4) * fZDWsfFRp3), nUIvmoc4.zDWsfFRp() + (fZDWsfFRp3 * ((nUIvmoc4.zDWsfFRp() - nUIvmoc2.zDWsfFRp()) / fZDWsfFRp4)));
        if (osx7Pl0E(nUIvmoc5)) {
            if (!osx7Pl0E(nUIvmoc6) || Math.abs(i10 - oZ7qYn(nUIvmoc3, nUIvmoc5).eLbhX59K()) + Math.abs(i11 - oZ7qYn(nUIvmoc2, nUIvmoc5).eLbhX59K()) <= Math.abs(i10 - oZ7qYn(nUIvmoc3, nUIvmoc6).eLbhX59K()) + Math.abs(i11 - oZ7qYn(nUIvmoc2, nUIvmoc6).eLbhX59K())) {
                return nUIvmoc5;
            }
        } else if (!osx7Pl0E(nUIvmoc6)) {
            return null;
        }
        return nUIvmoc6;
    }

    public W7Cnq5 eLbhX59K() throws Bv3FS {
        NUIvmoc nUIvmoc;
        NUIvmoc nUIvmoc2;
        p095d1.AAnYcst aAnYcstDUI84;
        NUIvmoc[] nUIvmocArrELbhX59K = this.aXYSYCVY.eLbhX59K();
        NUIvmoc nUIvmoc3 = nUIvmocArrELbhX59K[0];
        NUIvmoc nUIvmoc4 = nUIvmocArrELbhX59K[1];
        NUIvmoc nUIvmoc5 = nUIvmocArrELbhX59K[2];
        NUIvmoc nUIvmoc6 = nUIvmocArrELbhX59K[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(oZ7qYn(nUIvmoc3, nUIvmoc4));
        arrayList.add(oZ7qYn(nUIvmoc3, nUIvmoc5));
        arrayList.add(oZ7qYn(nUIvmoc4, nUIvmoc6));
        arrayList.add(oZ7qYn(nUIvmoc5, nUIvmoc6));
        NUIvmoc nUIvmoc7 = null;
        Collections.sort(arrayList, new RFQ3AA8());
        AAnYcst aAnYcst = (AAnYcst) arrayList.get(0);
        AAnYcst aAnYcst2 = (AAnYcst) arrayList.get(1);
        HashMap map = new HashMap();
        ivfTYNl(map, aAnYcst.eszJ2B0a());
        ivfTYNl(map, aAnYcst.aXYSYCVY());
        ivfTYNl(map, aAnYcst2.eszJ2B0a());
        ivfTYNl(map, aAnYcst2.aXYSYCVY());
        NUIvmoc nUIvmoc8 = null;
        NUIvmoc nUIvmoc9 = null;
        for (Map.Entry entry : map.entrySet()) {
            NUIvmoc nUIvmoc10 = (NUIvmoc) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                nUIvmoc8 = nUIvmoc10;
            } else if (nUIvmoc7 == null) {
                nUIvmoc7 = nUIvmoc10;
            } else {
                nUIvmoc9 = nUIvmoc10;
            }
        }
        if (nUIvmoc7 == null || nUIvmoc8 == null || nUIvmoc9 == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        NUIvmoc[] nUIvmocArr = {nUIvmoc7, nUIvmoc8, nUIvmoc9};
        NUIvmoc.ivfTYNl(nUIvmocArr);
        NUIvmoc nUIvmoc11 = nUIvmocArr[0];
        NUIvmoc nUIvmoc12 = nUIvmocArr[1];
        NUIvmoc nUIvmoc13 = nUIvmocArr[2];
        if (!map.containsKey(nUIvmoc3)) {
            nUIvmoc4 = nUIvmoc3;
        } else if (map.containsKey(nUIvmoc4)) {
            nUIvmoc4 = !map.containsKey(nUIvmoc5) ? nUIvmoc5 : nUIvmoc6;
        }
        int iELbhX59K = oZ7qYn(nUIvmoc13, nUIvmoc4).eLbhX59K();
        int iELbhX59K2 = oZ7qYn(nUIvmoc11, nUIvmoc4).eLbhX59K();
        if ((iELbhX59K & 1) == 1) {
            iELbhX59K++;
        }
        int i10 = iELbhX59K + 2;
        if ((iELbhX59K2 & 1) == 1) {
            iELbhX59K2++;
        }
        int i11 = iELbhX59K2 + 2;
        if (i10 * 4 >= i11 * 7 || i11 * 4 >= i10 * 7) {
            nUIvmoc = nUIvmoc13;
            NUIvmoc nUIvmocAXYSYCVY = aXYSYCVY(nUIvmoc12, nUIvmoc11, nUIvmoc, nUIvmoc4, i10, i11);
            nUIvmoc11 = nUIvmoc11;
            if (nUIvmocAXYSYCVY != null) {
                nUIvmoc4 = nUIvmocAXYSYCVY;
            }
            int iELbhX59K3 = oZ7qYn(nUIvmoc, nUIvmoc4).eLbhX59K();
            int iELbhX59K4 = oZ7qYn(nUIvmoc11, nUIvmoc4).eLbhX59K();
            if ((iELbhX59K3 & 1) == 1) {
                iELbhX59K3++;
            }
            int i12 = iELbhX59K3;
            if ((iELbhX59K4 & 1) == 1) {
                iELbhX59K4++;
            }
            nUIvmoc2 = nUIvmoc12;
            aAnYcstDUI84 = dUI84(this.eszJ2B0a, nUIvmoc, nUIvmoc2, nUIvmoc11, nUIvmoc4, i12, iELbhX59K4);
        } else {
            nUIvmoc = nUIvmoc13;
            NUIvmoc nUIvmocEszJ2B0a = eszJ2B0a(nUIvmoc12, nUIvmoc11, nUIvmoc, nUIvmoc4, Math.min(i11, i10));
            if (nUIvmocEszJ2B0a != null) {
                nUIvmoc4 = nUIvmocEszJ2B0a;
            }
            int iMax = Math.max(oZ7qYn(nUIvmoc, nUIvmoc4).eLbhX59K(), oZ7qYn(nUIvmoc11, nUIvmoc4).eLbhX59K());
            int i13 = iMax + 1;
            if ((i13 & 1) == 1) {
                i13 = iMax + 2;
            }
            int i14 = i13;
            nUIvmoc2 = nUIvmoc12;
            aAnYcstDUI84 = dUI84(this.eszJ2B0a, nUIvmoc, nUIvmoc2, nUIvmoc11, nUIvmoc4, i14, i14);
        }
        return new W7Cnq5(aAnYcstDUI84, new NUIvmoc[]{nUIvmoc, nUIvmoc2, nUIvmoc11, nUIvmoc4});
    }

    public final NUIvmoc eszJ2B0a(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4, int i10) {
        float f10 = i10;
        float fZDWsfFRp = zDWsfFRp(nUIvmoc, nUIvmoc2) / f10;
        float fZDWsfFRp2 = zDWsfFRp(nUIvmoc3, nUIvmoc4);
        NUIvmoc nUIvmoc5 = new NUIvmoc(nUIvmoc4.eLbhX59K() + (((nUIvmoc4.eLbhX59K() - nUIvmoc3.eLbhX59K()) / fZDWsfFRp2) * fZDWsfFRp), nUIvmoc4.zDWsfFRp() + (fZDWsfFRp * ((nUIvmoc4.zDWsfFRp() - nUIvmoc3.zDWsfFRp()) / fZDWsfFRp2)));
        float fZDWsfFRp3 = zDWsfFRp(nUIvmoc, nUIvmoc3) / f10;
        float fZDWsfFRp4 = zDWsfFRp(nUIvmoc2, nUIvmoc4);
        NUIvmoc nUIvmoc6 = new NUIvmoc(nUIvmoc4.eLbhX59K() + (((nUIvmoc4.eLbhX59K() - nUIvmoc2.eLbhX59K()) / fZDWsfFRp4) * fZDWsfFRp3), nUIvmoc4.zDWsfFRp() + (fZDWsfFRp3 * ((nUIvmoc4.zDWsfFRp() - nUIvmoc2.zDWsfFRp()) / fZDWsfFRp4)));
        if (osx7Pl0E(nUIvmoc5)) {
            if (!osx7Pl0E(nUIvmoc6) || Math.abs(oZ7qYn(nUIvmoc3, nUIvmoc5).eLbhX59K() - oZ7qYn(nUIvmoc2, nUIvmoc5).eLbhX59K()) <= Math.abs(oZ7qYn(nUIvmoc3, nUIvmoc6).eLbhX59K() - oZ7qYn(nUIvmoc2, nUIvmoc6).eLbhX59K())) {
                return nUIvmoc5;
            }
        } else if (!osx7Pl0E(nUIvmoc6)) {
            return null;
        }
        return nUIvmoc6;
    }

    public final AAnYcst oZ7qYn(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        int iELbhX59K = (int) nUIvmoc.eLbhX59K();
        int iZDWsfFRp = (int) nUIvmoc.zDWsfFRp();
        int iELbhX59K2 = (int) nUIvmoc2.eLbhX59K();
        int iZDWsfFRp2 = (int) nUIvmoc2.zDWsfFRp();
        int i10 = 0;
        boolean z10 = Math.abs(iZDWsfFRp2 - iZDWsfFRp) > Math.abs(iELbhX59K2 - iELbhX59K);
        if (z10) {
            iZDWsfFRp = iELbhX59K;
            iELbhX59K = iZDWsfFRp;
            iZDWsfFRp2 = iELbhX59K2;
            iELbhX59K2 = iZDWsfFRp2;
        }
        int iAbs = Math.abs(iELbhX59K2 - iELbhX59K);
        int iAbs2 = Math.abs(iZDWsfFRp2 - iZDWsfFRp);
        int i11 = (-iAbs) / 2;
        int i12 = iZDWsfFRp < iZDWsfFRp2 ? 1 : -1;
        int i13 = iELbhX59K >= iELbhX59K2 ? -1 : 1;
        boolean zIvfTYNl = this.eszJ2B0a.ivfTYNl(z10 ? iZDWsfFRp : iELbhX59K, z10 ? iELbhX59K : iZDWsfFRp);
        while (iELbhX59K != iELbhX59K2) {
            boolean zIvfTYNl2 = this.eszJ2B0a.ivfTYNl(z10 ? iZDWsfFRp : iELbhX59K, z10 ? iELbhX59K : iZDWsfFRp);
            if (zIvfTYNl2 != zIvfTYNl) {
                i10++;
                zIvfTYNl = zIvfTYNl2;
            }
            i11 += iAbs2;
            if (i11 > 0) {
                if (iZDWsfFRp == iZDWsfFRp2) {
                    break;
                }
                iZDWsfFRp += i12;
                i11 -= iAbs;
            }
            iELbhX59K += i13;
        }
        return new AAnYcst(nUIvmoc, nUIvmoc2, i10);
    }

    public final boolean osx7Pl0E(NUIvmoc nUIvmoc) {
        return nUIvmoc.eLbhX59K() >= 0.0f && nUIvmoc.eLbhX59K() < ((float) this.eszJ2B0a.uYRSwDm()) && nUIvmoc.zDWsfFRp() > 0.0f && nUIvmoc.zDWsfFRp() < ((float) this.eszJ2B0a.rjljd6i());
    }
}
