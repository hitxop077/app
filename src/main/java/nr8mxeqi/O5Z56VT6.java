package nr8mxeqi;

import android.util.Pair;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.PxxW8Q1;
import com.google.common.collect.UhFXwfhx;
import java.util.Arrays;
import muq3905x.Db8eU7XV;
import muq3905x.DrXCNOo9;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O5Z56VT6 extends IMpOqqn {
    public MY3jR eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String[] aXYSYCVY;
        public final Db8eU7XV dUI84;
        public final int[] eLbhX59K;
        public final int eszJ2B0a;
        public final int[] ivfTYNl;
        public final int[][][] osx7Pl0E;
        public final Db8eU7XV[] zDWsfFRp;

        public MY3jR(String[] strArr, int[] iArr, Db8eU7XV[] db8eU7XVArr, int[] iArr2, int[][][] iArr3, Db8eU7XV db8eU7XV) {
            this.aXYSYCVY = strArr;
            this.eLbhX59K = iArr;
            this.zDWsfFRp = db8eU7XVArr;
            this.osx7Pl0E = iArr3;
            this.ivfTYNl = iArr2;
            this.dUI84 = db8eU7XV;
            this.eszJ2B0a = iArr.length;
        }

        public int aXYSYCVY(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.zDWsfFRp[i10].aXYSYCVY(i11).eLbhX59K(iArr[i12]).ca3iT;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !YcaGN.eLbhX59K(str, str2);
                }
                iMin = Math.min(iMin, GAJbYy.qLLw0g(this.osx7Pl0E[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.ivfTYNl[i10]) : iMin;
        }

        public int dUI84(int i10, int i11, int i12) {
            return GAJbYy.n84TFkA9(eLbhX59K(i10, i11, i12));
        }

        public int eLbhX59K(int i10, int i11, int i12) {
            return this.osx7Pl0E[i10][i11][i12];
        }

        public int eszJ2B0a(int i10, int i11, boolean z10) {
            int i12 = this.zDWsfFRp[i10].aXYSYCVY(i11).njNibPNp;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iDUI84 = dUI84(i10, i11, i14);
                if (iDUI84 == 4 || (z10 && iDUI84 == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return aXYSYCVY(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int ivfTYNl(int i10) {
            return this.eLbhX59K[i10];
        }

        public Db8eU7XV oZ7qYn() {
            return this.dUI84;
        }

        public Db8eU7XV osx7Pl0E(int i10) {
            return this.zDWsfFRp[i10];
        }

        public int zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    public static int[] q1ORKN(GAJbYy[] gAJbYyArr) {
        int length = gAJbYyArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = gAJbYyArr[i10].jdF33N();
        }
        return iArr;
    }

    public static int[] qLLw0g(GAJbYy gAJbYy, DrXCNOo9 drXCNOo9) {
        int[] iArr = new int[drXCNOo9.njNibPNp];
        for (int i10 = 0; i10 < drXCNOo9.njNibPNp; i10++) {
            iArr[i10] = gAJbYy.aXYSYCVY(drXCNOo9.eLbhX59K(i10));
        }
        return iArr;
    }

    public static Kb9URZ rjljd6i(AXWzg4r[] aXWzg4rArr, MY3jR mY3jR) {
        UhFXwfhx.MY3jR mY3jR2 = new UhFXwfhx.MY3jR();
        for (int i10 = 0; i10 < mY3jR.zDWsfFRp(); i10++) {
            Db8eU7XV db8eU7XVOsx7Pl0E = mY3jR.osx7Pl0E(i10);
            AXWzg4r aXWzg4r = aXWzg4rArr[i10];
            for (int i11 = 0; i11 < db8eU7XVOsx7Pl0E.njNibPNp; i11++) {
                DrXCNOo9 drXCNOo9AXYSYCVY = db8eU7XVOsx7Pl0E.aXYSYCVY(i11);
                int i12 = drXCNOo9AXYSYCVY.njNibPNp;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < drXCNOo9AXYSYCVY.njNibPNp; i13++) {
                    iArr[i13] = mY3jR.dUI84(i10, i11, i13);
                    zArr[i13] = (aXWzg4r == null || !aXWzg4r.osx7Pl0E().equals(drXCNOo9AXYSYCVY) || aXWzg4r.ivfTYNl(i13) == -1) ? false : true;
                }
                mY3jR2.eszJ2B0a(new Kb9URZ.MY3jR(drXCNOo9AXYSYCVY, iArr, mY3jR.ivfTYNl(i10), zArr));
            }
        }
        Db8eU7XV db8eU7XVOZ7qYn = mY3jR.oZ7qYn();
        for (int i14 = 0; i14 < db8eU7XVOZ7qYn.njNibPNp; i14++) {
            DrXCNOo9 drXCNOo9AXYSYCVY2 = db8eU7XVOZ7qYn.aXYSYCVY(i14);
            int[] iArr2 = new int[drXCNOo9AXYSYCVY2.njNibPNp];
            Arrays.fill(iArr2, 0);
            mY3jR2.eszJ2B0a(new Kb9URZ.MY3jR(drXCNOo9AXYSYCVY2, iArr2, t3jmd7k.XR9Xco.rjljd6i(drXCNOo9AXYSYCVY2.eLbhX59K(0).ca3iT), new boolean[drXCNOo9AXYSYCVY2.njNibPNp]));
        }
        return new Kb9URZ(mY3jR2.ivfTYNl());
    }

    public static int zPJpxWz(GAJbYy[] gAJbYyArr, DrXCNOo9 drXCNOo9, int[] iArr, boolean z10) {
        int length = gAJbYyArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < gAJbYyArr.length; i11++) {
            GAJbYy gAJbYy = gAJbYyArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < drXCNOo9.njNibPNp; i12++) {
                iMax = Math.max(iMax, GAJbYy.n84TFkA9(gAJbYy.aXYSYCVY(drXCNOo9.eLbhX59K(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    @Override // nr8mxeqi.IMpOqqn
    public final PGzD6265 dUI84(GAJbYy[] gAJbYyArr, Db8eU7XV db8eU7XV, muq3905x.IMpOqqn.AAnYcst aAnYcst, FgkUs1 fgkUs1) {
        int[] iArr = new int[gAJbYyArr.length + 1];
        int length = gAJbYyArr.length + 1;
        DrXCNOo9[][] drXCNOo9Arr = new DrXCNOo9[length][];
        int[][][] iArr2 = new int[gAJbYyArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = db8eU7XV.njNibPNp;
            drXCNOo9Arr[i10] = new DrXCNOo9[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrQ1ORKN = q1ORKN(gAJbYyArr);
        for (int i12 = 0; i12 < db8eU7XV.njNibPNp; i12++) {
            DrXCNOo9 drXCNOo9AXYSYCVY = db8eU7XV.aXYSYCVY(i12);
            int iZPJpxWz = zPJpxWz(gAJbYyArr, drXCNOo9AXYSYCVY, iArr, t3jmd7k.XR9Xco.rjljd6i(drXCNOo9AXYSYCVY.eLbhX59K(0).ca3iT) == 5);
            int[] iArrQLLw0g = iZPJpxWz == gAJbYyArr.length ? new int[drXCNOo9AXYSYCVY.njNibPNp] : qLLw0g(gAJbYyArr[iZPJpxWz], drXCNOo9AXYSYCVY);
            int i13 = iArr[iZPJpxWz];
            drXCNOo9Arr[iZPJpxWz][i13] = drXCNOo9AXYSYCVY;
            iArr2[iZPJpxWz][i13] = iArrQLLw0g;
            iArr[iZPJpxWz] = i13 + 1;
        }
        Db8eU7XV[] db8eU7XVArr = new Db8eU7XV[gAJbYyArr.length];
        String[] strArr = new String[gAJbYyArr.length];
        int[] iArr3 = new int[gAJbYyArr.length];
        for (int i14 = 0; i14 < gAJbYyArr.length; i14++) {
            int i15 = iArr[i14];
            db8eU7XVArr[i14] = new Db8eU7XV((DrXCNOo9[]) YcaGN.u4hrVG5i(drXCNOo9Arr[i14], i15));
            iArr2[i14] = (int[][]) YcaGN.u4hrVG5i(iArr2[i14], i15);
            strArr[i14] = gAJbYyArr[i14].getName();
            iArr3[i14] = gAJbYyArr[i14].rjljd6i();
        }
        MY3jR mY3jR = new MY3jR(strArr, iArr3, db8eU7XVArr, iArrQ1ORKN, iArr2, new Db8eU7XV((DrXCNOo9[]) YcaGN.u4hrVG5i(drXCNOo9Arr[gAJbYyArr.length], iArr[gAJbYyArr.length])));
        Pair pairUTIfLNK0 = uTIfLNK0(mY3jR, iArr2, iArrQ1ORKN, aAnYcst, fgkUs1);
        return new PGzD6265((PxxW8Q1[]) pairUTIfLNK0.first, (Gyx10a[]) pairUTIfLNK0.second, rjljd6i((AXWzg4r[]) pairUTIfLNK0.second, mY3jR), mY3jR);
    }

    @Override // nr8mxeqi.IMpOqqn
    public final void osx7Pl0E(Object obj) {
        this.eLbhX59K = (MY3jR) obj;
    }

    public abstract Pair uTIfLNK0(MY3jR mY3jR, int[][][] iArr, int[] iArr2, muq3905x.IMpOqqn.AAnYcst aAnYcst, FgkUs1 fgkUs1);
}
