package nr8mxeqi;

import com.google.android.exoplayer2.FgkUs1;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.common.collect.AWBQ0Hz;
import com.google.common.collect.CkUmZ9;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import muq3905x.DrXCNOo9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends RFQ3AA8 {
    public float jAM6dcNA;
    public final UhFXwfhx mTWLV;
    public long n84TFkA9;
    public final ay2txtgj.N1vNRFSd oZ7qYn;
    public int oyaOvpOs;
    public final int q1ORKN;
    public final long qLLw0g;
    public final t3jmd7k.LNd998w rJCQt16;
    public final long rjljd6i;
    public int rtsRj;
    public final int uTIfLNK0;
    public final float uYRSwDm;
    public final float yxejkub;
    public final long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Gyx10a.AAnYcst {
        public final int aXYSYCVY;
        public final float dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public final t3jmd7k.LNd998w oZ7qYn;
        public final float osx7Pl0E;
        public final int zDWsfFRp;

        public AAnYcst() {
            this(ModuleDescriptor.MODULE_VERSION, 25000, 25000, 0.7f);
        }

        public MY3jR aXYSYCVY(DrXCNOo9 drXCNOo9, int[] iArr, int i10, ay2txtgj.N1vNRFSd n1vNRFSd, UhFXwfhx uhFXwfhx) {
            return new MY3jR(drXCNOo9, iArr, i10, n1vNRFSd, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, uhFXwfhx, this.oZ7qYn);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // nr8mxeqi.Gyx10a.AAnYcst
        public final Gyx10a[] eszJ2B0a(Gyx10a.MY3jR[] mY3jRArr, ay2txtgj.N1vNRFSd n1vNRFSd, muq3905x.IMpOqqn.AAnYcst aAnYcst, FgkUs1 fgkUs1) {
            ay2txtgj.N1vNRFSd n1vNRFSd2;
            Gyx10a gyx10aAXYSYCVY;
            UhFXwfhx uhFXwfhxMTWLV = MY3jR.mTWLV(mY3jRArr);
            Gyx10a[] gyx10aArr = new Gyx10a[mY3jRArr.length];
            int i10 = 0;
            while (i10 < mY3jRArr.length) {
                Gyx10a.MY3jR mY3jR = mY3jRArr[i10];
                if (mY3jR != null) {
                    int[] iArr = mY3jR.aXYSYCVY;
                    if (iArr.length == 0) {
                        n1vNRFSd2 = n1vNRFSd;
                    } else {
                        if (iArr.length == 1) {
                            gyx10aAXYSYCVY = new NUIvmoc(mY3jR.eszJ2B0a, iArr[0], mY3jR.eLbhX59K);
                            n1vNRFSd2 = n1vNRFSd;
                        } else {
                            n1vNRFSd2 = n1vNRFSd;
                            gyx10aAXYSYCVY = aXYSYCVY(mY3jR.eszJ2B0a, iArr, mY3jR.eLbhX59K, n1vNRFSd2, (UhFXwfhx) uhFXwfhxMTWLV.get(i10));
                        }
                        gyx10aArr[i10] = gyx10aAXYSYCVY;
                    }
                } else {
                    n1vNRFSd2 = n1vNRFSd;
                }
                i10++;
                n1vNRFSd = n1vNRFSd2;
            }
            return gyx10aArr;
        }

        public AAnYcst(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, t3jmd7k.LNd998w.eszJ2B0a);
        }

        public AAnYcst(int i10, int i11, int i12, int i13, int i14, float f10, float f11, t3jmd7k.LNd998w lNd998w) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
            this.ivfTYNl = i14;
            this.osx7Pl0E = f10;
            this.dUI84 = f11;
            this.oZ7qYn = lNd998w;
        }
    }

    /* JADX INFO: renamed from: nr8mxeqi.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2136MY3jR {
        public final long aXYSYCVY;
        public final long eszJ2B0a;

        public C2136MY3jR(long j10, long j11) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2136MY3jR)) {
                return false;
            }
            C2136MY3jR c2136MY3jR = (C2136MY3jR) obj;
            return this.eszJ2B0a == c2136MY3jR.eszJ2B0a && this.aXYSYCVY == c2136MY3jR.aXYSYCVY;
        }

        public int hashCode() {
            return (((int) this.eszJ2B0a) * 31) + ((int) this.aXYSYCVY);
        }
    }

    public MY3jR(DrXCNOo9 drXCNOo9, int[] iArr, int i10, ay2txtgj.N1vNRFSd n1vNRFSd, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, t3jmd7k.LNd998w lNd998w) {
        long j13;
        super(drXCNOo9, iArr, i10);
        if (j12 < j10) {
            t3jmd7k.O5Z56VT6.rjljd6i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.oZ7qYn = n1vNRFSd;
        this.rjljd6i = j10 * 1000;
        this.zPJpxWz = j11 * 1000;
        this.qLLw0g = j13 * 1000;
        this.q1ORKN = i11;
        this.uTIfLNK0 = i12;
        this.uYRSwDm = f10;
        this.yxejkub = f11;
        this.mTWLV = UhFXwfhx.copyOf((Collection) list);
        this.rJCQt16 = lNd998w;
        this.jAM6dcNA = 1.0f;
        this.oyaOvpOs = 0;
        this.n84TFkA9 = -9223372036854775807L;
    }

    public static UhFXwfhx jAM6dcNA(long[][] jArr) {
        AWBQ0Hz aWBQ0HzDUI84 = CkUmZ9.ivfTYNl().eszJ2B0a().dUI84();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    aWBQ0HzDUI84.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return UhFXwfhx.copyOf(aWBQ0HzDUI84.values());
    }

    public static UhFXwfhx mTWLV(Gyx10a.MY3jR[] mY3jRArr) {
        ArrayList arrayList = new ArrayList();
        for (Gyx10a.MY3jR mY3jR : mY3jRArr) {
            if (mY3jR == null || mY3jR.aXYSYCVY.length <= 1) {
                arrayList.add(null);
            } else {
                UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
                mY3jRBuilder.eszJ2B0a(new C2136MY3jR(0L, 0L));
                arrayList.add(mY3jRBuilder);
            }
        }
        long[][] jArrRJCQt16 = rJCQt16(mY3jRArr);
        int[] iArr = new int[jArrRJCQt16.length];
        long[] jArr = new long[jArrRJCQt16.length];
        for (int i10 = 0; i10 < jArrRJCQt16.length; i10++) {
            long[] jArr2 = jArrRJCQt16[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        yxejkub(arrayList, jArr);
        UhFXwfhx uhFXwfhxJAM6dcNA = jAM6dcNA(jArrRJCQt16);
        for (int i11 = 0; i11 < uhFXwfhxJAM6dcNA.size(); i11++) {
            int iIntValue = ((Integer) uhFXwfhxJAM6dcNA.get(i11)).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrRJCQt16[iIntValue][i12];
            yxejkub(arrayList, jArr);
        }
        for (int i13 = 0; i13 < mY3jRArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        yxejkub(arrayList, jArr);
        UhFXwfhx.MY3jR mY3jRBuilder2 = UhFXwfhx.builder();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            UhFXwfhx.MY3jR mY3jR2 = (UhFXwfhx.MY3jR) arrayList.get(i14);
            mY3jRBuilder2.eszJ2B0a(mY3jR2 == null ? UhFXwfhx.of() : mY3jR2.ivfTYNl());
        }
        return mY3jRBuilder2.ivfTYNl();
    }

    public static long[][] rJCQt16(Gyx10a.MY3jR[] mY3jRArr) {
        long[][] jArr = new long[mY3jRArr.length][];
        for (int i10 = 0; i10 < mY3jRArr.length; i10++) {
            Gyx10a.MY3jR mY3jR = mY3jRArr[i10];
            if (mY3jR == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[mY3jR.aXYSYCVY.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = mY3jR.aXYSYCVY;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    jArr[i10][i11] = mY3jR.eszJ2B0a.eLbhX59K(iArr[i11]).pz7TsV;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    public static void yxejkub(List list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            UhFXwfhx.MY3jR mY3jR = (UhFXwfhx.MY3jR) list.get(i10);
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(new C2136MY3jR(j10, jArr[i10]));
            }
        }
    }

    @Override // nr8mxeqi.RFQ3AA8, nr8mxeqi.Gyx10a
    public void dUI84() {
        this.n84TFkA9 = -9223372036854775807L;
    }

    @Override // nr8mxeqi.Gyx10a
    public int eszJ2B0a() {
        return this.rtsRj;
    }

    @Override // nr8mxeqi.RFQ3AA8, nr8mxeqi.Gyx10a
    public void qLLw0g(float f10) {
        this.jAM6dcNA = f10;
    }

    @Override // nr8mxeqi.RFQ3AA8, nr8mxeqi.Gyx10a
    public void zDWsfFRp() {
    }
}
