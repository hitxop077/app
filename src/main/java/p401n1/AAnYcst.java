package p401n1;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;
import com.google.zxing.O5Z56VT6;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p758z1.LNd998w;
import p758z1.N1vNRFSd;
import p758z1.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends N1vNRFSd {
    public static final XbU7b[] osx7Pl0E = new XbU7b[0];

    /* JADX INFO: renamed from: n1.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1571AAnYcst implements Serializable, Comparator {
        private C1571AAnYcst() {
        }

        @Override // java.util.Comparator
        public int compare(LNd998w lNd998w, LNd998w lNd998w2) {
            double dRjljd6i = lNd998w2.rjljd6i() - lNd998w.rjljd6i();
            if (dRjljd6i < 0.0d) {
                return -1;
            }
            return dRjljd6i > 0.0d ? 1 : 0;
        }
    }

    public AAnYcst(p095d1.AAnYcst aAnYcst, O5Z56VT6 o5z56vt6) {
        super(aAnYcst, o5z56vt6);
    }

    public final LNd998w[][] jAM6dcNA() throws Bv3FS {
        List listQ1ORKN = q1ORKN();
        int size = listQ1ORKN.size();
        if (size < 3) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (size == 3) {
            return new LNd998w[][]{new LNd998w[]{(LNd998w) listQ1ORKN.get(0), (LNd998w) listQ1ORKN.get(1), (LNd998w) listQ1ORKN.get(2)}};
        }
        Collections.sort(listQ1ORKN, new C1571AAnYcst());
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size - 2; i10++) {
            LNd998w lNd998w = (LNd998w) listQ1ORKN.get(i10);
            if (lNd998w != null) {
                for (int i11 = i10 + 1; i11 < size - 1; i11++) {
                    LNd998w lNd998w2 = (LNd998w) listQ1ORKN.get(i11);
                    if (lNd998w2 != null) {
                        float fRjljd6i = (lNd998w.rjljd6i() - lNd998w2.rjljd6i()) / Math.min(lNd998w.rjljd6i(), lNd998w2.rjljd6i());
                        if (Math.abs(lNd998w.rjljd6i() - lNd998w2.rjljd6i()) > 0.5f && fRjljd6i >= 0.05f) {
                            break;
                        }
                        for (int i12 = i11 + 1; i12 < size; i12++) {
                            LNd998w lNd998w3 = (LNd998w) listQ1ORKN.get(i12);
                            if (lNd998w3 != null) {
                                float fRjljd6i2 = (lNd998w2.rjljd6i() - lNd998w3.rjljd6i()) / Math.min(lNd998w2.rjljd6i(), lNd998w3.rjljd6i());
                                if (Math.abs(lNd998w2.rjljd6i() - lNd998w3.rjljd6i()) > 0.5f && fRjljd6i2 >= 0.05f) {
                                    break;
                                }
                                LNd998w[] lNd998wArr = {lNd998w, lNd998w2, lNd998w3};
                                NUIvmoc.ivfTYNl(lNd998wArr);
                                XbU7b xbU7b = new XbU7b(lNd998wArr);
                                float fAXYSYCVY = NUIvmoc.aXYSYCVY(xbU7b.aXYSYCVY(), xbU7b.eszJ2B0a());
                                float fAXYSYCVY2 = NUIvmoc.aXYSYCVY(xbU7b.eLbhX59K(), xbU7b.eszJ2B0a());
                                float fAXYSYCVY3 = NUIvmoc.aXYSYCVY(xbU7b.aXYSYCVY(), xbU7b.eLbhX59K());
                                float fRjljd6i3 = (fAXYSYCVY + fAXYSYCVY3) / (lNd998w.rjljd6i() * 2.0f);
                                if (fRjljd6i3 <= 180.0f && fRjljd6i3 >= 9.0f && Math.abs((fAXYSYCVY - fAXYSYCVY3) / Math.min(fAXYSYCVY, fAXYSYCVY3)) < 0.1f) {
                                    float fSqrt = (float) Math.sqrt((fAXYSYCVY * fAXYSYCVY) + (fAXYSYCVY3 * fAXYSYCVY3));
                                    if (Math.abs((fAXYSYCVY2 - fSqrt) / Math.min(fAXYSYCVY2, fSqrt)) < 0.1f) {
                                        arrayList.add(lNd998wArr);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw Bv3FS.getNotFoundInstance();
        }
        return (LNd998w[][]) arrayList.toArray(new LNd998w[arrayList.size()][]);
    }

    public XbU7b[] rJCQt16(Map map) throws Bv3FS {
        boolean z10 = map != null && map.containsKey(com.google.zxing.N1vNRFSd.TRY_HARDER);
        p095d1.AAnYcst aAnYcstQLLw0g = qLLw0g();
        int iRjljd6i = aAnYcstQLLw0g.rjljd6i();
        int iUYRSwDm = aAnYcstQLLw0g.uYRSwDm();
        int i10 = (iRjljd6i * 3) / 388;
        if (i10 < 3 || z10) {
            i10 = 3;
        }
        int[] iArr = new int[5];
        for (int i11 = i10 - 1; i11 < iRjljd6i; i11 += i10) {
            aXYSYCVY(iArr);
            int i12 = 0;
            for (int i13 = 0; i13 < iUYRSwDm; i13++) {
                if (aAnYcstQLLw0g.ivfTYNl(i13, i11)) {
                    if ((i12 & 1) == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if ((i12 & 1) != 0) {
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 != 4) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else if (N1vNRFSd.oZ7qYn(iArr) && uTIfLNK0(iArr, i11, i13)) {
                    aXYSYCVY(iArr);
                    i12 = 0;
                } else {
                    mTWLV(iArr);
                    i12 = 3;
                }
            }
            if (N1vNRFSd.oZ7qYn(iArr)) {
                uTIfLNK0(iArr, i11, iUYRSwDm);
            }
        }
        LNd998w[][] lNd998wArrJAM6dcNA = jAM6dcNA();
        ArrayList arrayList = new ArrayList();
        for (LNd998w[] lNd998wArr : lNd998wArrJAM6dcNA) {
            NUIvmoc.ivfTYNl(lNd998wArr);
            arrayList.add(new XbU7b(lNd998wArr));
        }
        return arrayList.isEmpty() ? osx7Pl0E : (XbU7b[]) arrayList.toArray(new XbU7b[arrayList.size()]);
    }
}
