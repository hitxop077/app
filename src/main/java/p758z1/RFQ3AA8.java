package p758z1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.NUIvmoc;
import com.google.zxing.O5Z56VT6;
import java.util.Map;
import p095d1.AAnYcst;
import p095d1.HicDZW;
import p095d1.Lx1jI;
import p095d1.W7Cnq5;
import p124e1.MY3jR;
import p729y1.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public O5Z56VT6 aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    public RFQ3AA8(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public static int eLbhX59K(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, float f10) throws Bv3FS {
        int iELbhX59K = (MY3jR.eLbhX59K(NUIvmoc.aXYSYCVY(nUIvmoc, nUIvmoc2) / f10) + MY3jR.eLbhX59K(NUIvmoc.aXYSYCVY(nUIvmoc, nUIvmoc3) / f10)) / 2;
        int i10 = iELbhX59K + 7;
        int i11 = i10 & 3;
        if (i11 == 0) {
            return iELbhX59K + 8;
        }
        if (i11 == 2) {
            return iELbhX59K + 6;
        }
        if (i11 != 3) {
            return i10;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public static AAnYcst rjljd6i(AAnYcst aAnYcst, Lx1jI lx1jI, int i10) {
        return HicDZW.aXYSYCVY().zDWsfFRp(aAnYcst, i10, i10, lx1jI);
    }

    public static Lx1jI zDWsfFRp(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4, int i10) {
        float fELbhX59K;
        float fZDWsfFRp;
        float f10;
        float f11 = i10 - 3.5f;
        if (nUIvmoc4 != null) {
            fELbhX59K = nUIvmoc4.eLbhX59K();
            fZDWsfFRp = nUIvmoc4.zDWsfFRp();
            f10 = f11 - 3.0f;
        } else {
            fELbhX59K = (nUIvmoc2.eLbhX59K() - nUIvmoc.eLbhX59K()) + nUIvmoc3.eLbhX59K();
            fZDWsfFRp = (nUIvmoc2.zDWsfFRp() - nUIvmoc.zDWsfFRp()) + nUIvmoc3.zDWsfFRp();
            f10 = f11;
        }
        return Lx1jI.aXYSYCVY(3.5f, 3.5f, f11, 3.5f, f10, f10, 3.5f, f11, nUIvmoc.eLbhX59K(), nUIvmoc.zDWsfFRp(), nUIvmoc2.eLbhX59K(), nUIvmoc2.zDWsfFRp(), fELbhX59K, fZDWsfFRp, nUIvmoc3.eLbhX59K(), nUIvmoc3.zDWsfFRp());
    }

    public final float aXYSYCVY(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        float fQLLw0g = qLLw0g((int) nUIvmoc.eLbhX59K(), (int) nUIvmoc.zDWsfFRp(), (int) nUIvmoc2.eLbhX59K(), (int) nUIvmoc2.zDWsfFRp());
        float fQLLw0g2 = qLLw0g((int) nUIvmoc2.eLbhX59K(), (int) nUIvmoc2.zDWsfFRp(), (int) nUIvmoc.eLbhX59K(), (int) nUIvmoc.zDWsfFRp());
        if (Float.isNaN(fQLLw0g)) {
            return fQLLw0g2 / 7.0f;
        }
        return Float.isNaN(fQLLw0g2) ? fQLLw0g / 7.0f : (fQLLw0g + fQLLw0g2) / 14.0f;
    }

    public final AAnYcst dUI84() {
        return this.eszJ2B0a;
    }

    public final float eszJ2B0a(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3) {
        return (aXYSYCVY(nUIvmoc, nUIvmoc2) + aXYSYCVY(nUIvmoc, nUIvmoc3)) / 2.0f;
    }

    public final W7Cnq5 ivfTYNl(Map map) {
        O5Z56VT6 o5z56vt6 = map == null ? null : (O5Z56VT6) map.get(N1vNRFSd.NEED_RESULT_POINT_CALLBACK);
        this.aXYSYCVY = o5z56vt6;
        return oZ7qYn(new N1vNRFSd(this.eszJ2B0a, o5z56vt6).osx7Pl0E(map));
    }

    public final W7Cnq5 oZ7qYn(XbU7b xbU7b) throws GU39Hcg, Bv3FS {
        MY3jR mY3jROsx7Pl0E;
        LNd998w lNd998wAXYSYCVY = xbU7b.aXYSYCVY();
        LNd998w lNd998wELbhX59K = xbU7b.eLbhX59K();
        LNd998w lNd998wEszJ2B0a = xbU7b.eszJ2B0a();
        float fEszJ2B0a = eszJ2B0a(lNd998wAXYSYCVY, lNd998wELbhX59K, lNd998wEszJ2B0a);
        if (fEszJ2B0a < 1.0f) {
            throw Bv3FS.getNotFoundInstance();
        }
        int iELbhX59K = eLbhX59K(lNd998wAXYSYCVY, lNd998wELbhX59K, lNd998wEszJ2B0a, fEszJ2B0a);
        JQAVH jqavhDUI84 = JQAVH.dUI84(iELbhX59K);
        int iIvfTYNl = jqavhDUI84.ivfTYNl() - 7;
        if (jqavhDUI84.zDWsfFRp().length <= 0) {
            mY3jROsx7Pl0E = null;
            break;
        }
        float fELbhX59K = (lNd998wELbhX59K.eLbhX59K() - lNd998wAXYSYCVY.eLbhX59K()) + lNd998wEszJ2B0a.eLbhX59K();
        float fZDWsfFRp = (lNd998wELbhX59K.zDWsfFRp() - lNd998wAXYSYCVY.zDWsfFRp()) + lNd998wEszJ2B0a.zDWsfFRp();
        float f10 = 1.0f - (3.0f / iIvfTYNl);
        int iELbhX59K2 = (int) (lNd998wAXYSYCVY.eLbhX59K() + ((fELbhX59K - lNd998wAXYSYCVY.eLbhX59K()) * f10));
        int iZDWsfFRp = (int) (lNd998wAXYSYCVY.zDWsfFRp() + (f10 * (fZDWsfFRp - lNd998wAXYSYCVY.zDWsfFRp())));
        int i10 = 4;
        while (true) {
            if (i10 > 16) {
                mY3jROsx7Pl0E = null;
                break;
            }
            try {
                mY3jROsx7Pl0E = osx7Pl0E(fEszJ2B0a, iELbhX59K2, iZDWsfFRp, i10);
                break;
            } catch (Bv3FS unused) {
                i10 <<= 1;
            }
        }
        return new W7Cnq5(rjljd6i(this.eszJ2B0a, zDWsfFRp(lNd998wAXYSYCVY, lNd998wELbhX59K, lNd998wEszJ2B0a, mY3jROsx7Pl0E, iELbhX59K), iELbhX59K), mY3jROsx7Pl0E == null ? new NUIvmoc[]{lNd998wEszJ2B0a, lNd998wAXYSYCVY, lNd998wELbhX59K} : new NUIvmoc[]{lNd998wEszJ2B0a, lNd998wAXYSYCVY, lNd998wELbhX59K, mY3jROsx7Pl0E});
    }

    public final MY3jR osx7Pl0E(float f10, int i10, int i11, float f11) throws Bv3FS {
        int i12 = (int) (f11 * f10);
        int iMax = Math.max(0, i10 - i12);
        int iMin = Math.min(this.eszJ2B0a.uYRSwDm() - 1, i10 + i12) - iMax;
        float f12 = 3.0f * f10;
        if (iMin < f12) {
            throw Bv3FS.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i11 - i12);
        int iMin2 = Math.min(this.eszJ2B0a.rjljd6i() - 1, i11 + i12) - iMax2;
        if (iMin2 >= f12) {
            return new AAnYcst(this.eszJ2B0a, iMax, iMax2, iMin, iMin2, f10, this.aXYSYCVY).eLbhX59K();
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public final float qLLw0g(int i10, int i11, int i12, int i13) {
        float fUYRSwDm;
        float fRjljd6i;
        float fZPJpxWz = zPJpxWz(i10, i11, i12, i13);
        int iUYRSwDm = i10 - (i12 - i10);
        int iRjljd6i = 0;
        if (iUYRSwDm < 0) {
            fUYRSwDm = i10 / (i10 - iUYRSwDm);
            iUYRSwDm = 0;
        } else if (iUYRSwDm >= this.eszJ2B0a.uYRSwDm()) {
            fUYRSwDm = ((this.eszJ2B0a.uYRSwDm() - 1) - i10) / (iUYRSwDm - i10);
            iUYRSwDm = this.eszJ2B0a.uYRSwDm() - 1;
        } else {
            fUYRSwDm = 1.0f;
        }
        float f10 = i11;
        int i14 = (int) (f10 - ((i13 - i11) * fUYRSwDm));
        if (i14 < 0) {
            fRjljd6i = f10 / (i11 - i14);
        } else if (i14 >= this.eszJ2B0a.rjljd6i()) {
            fRjljd6i = ((this.eszJ2B0a.rjljd6i() - 1) - i11) / (i14 - i11);
            iRjljd6i = this.eszJ2B0a.rjljd6i() - 1;
        } else {
            iRjljd6i = i14;
            fRjljd6i = 1.0f;
        }
        return (fZPJpxWz + zPJpxWz(i10, i11, (int) (i10 + ((iUYRSwDm - i10) * fRjljd6i)), iRjljd6i)) - 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[RETURN] */
    public final float zPJpxWz(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 1;
        boolean z10 = Math.abs(i13 - i11) > Math.abs(i12 - i10);
        if (z10) {
            i15 = i10;
            i14 = i11;
            i17 = i12;
            i16 = i13;
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        int iAbs = Math.abs(i16 - i14);
        int iAbs2 = Math.abs(i17 - i15);
        int i20 = 2;
        int i21 = (-iAbs) / 2;
        int i22 = i14 < i16 ? 1 : -1;
        int i23 = i15 < i17 ? 1 : -1;
        int i24 = i16 + i22;
        int i25 = i14;
        int i26 = i15;
        int i27 = 0;
        while (i25 != i24) {
            boolean z11 = z10;
            if ((i27 == i19 ? i19 : 0) == this.eszJ2B0a.ivfTYNl(z10 ? i26 : i25, z10 ? i25 : i26)) {
                if (i27 == 2) {
                    return MY3jR.aXYSYCVY(i25, i26, i14, i15);
                }
                i27++;
            }
            i21 += iAbs2;
            if (i21 > 0) {
                if (i26 == i17) {
                    i18 = 2;
                    if (i27 == i18) {
                        return MY3jR.aXYSYCVY(i24, i17, i14, i15);
                    }
                    return Float.NaN;
                }
                i26 += i23;
                i21 -= iAbs;
            }
            i25 += i22;
            iAbs = iAbs;
            z10 = z11;
            i19 = 1;
            i20 = 2;
        }
        i18 = i20;
        if (i27 == i18) {
            return MY3jR.aXYSYCVY(i24, i17, i14, i15);
        }
        return Float.NaN;
    }
}
