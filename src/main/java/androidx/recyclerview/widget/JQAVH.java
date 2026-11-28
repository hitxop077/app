package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static final Comparator eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public abstract boolean areContentsTheSame(int i10, int i11);

        public abstract boolean areItemsTheSame(int i10, int i11);

        public Object getChangePayload(int i10, int i11) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int zDWsfFRp;

        public GU39Hcg() {
        }

        public int aXYSYCVY() {
            return this.aXYSYCVY - this.eszJ2B0a;
        }

        public int eszJ2B0a() {
            return this.zDWsfFRp - this.eLbhX59K;
        }

        public GU39Hcg(int i10, int i11, int i12, int i13) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;
        public boolean ivfTYNl;
        public int zDWsfFRp;

        public boolean aXYSYCVY() {
            return this.zDWsfFRp - this.aXYSYCVY != this.eLbhX59K - this.eszJ2B0a;
        }

        public boolean eLbhX59K() {
            return this.zDWsfFRp - this.aXYSYCVY > this.eLbhX59K - this.eszJ2B0a;
        }

        public int eszJ2B0a() {
            return Math.min(this.eLbhX59K - this.eszJ2B0a, this.zDWsfFRp - this.aXYSYCVY);
        }

        public LNd998w zDWsfFRp() {
            if (!aXYSYCVY()) {
                int i10 = this.eszJ2B0a;
                return new LNd998w(i10, this.aXYSYCVY, this.eLbhX59K - i10);
            }
            if (this.ivfTYNl) {
                return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, eszJ2B0a());
            }
            return eLbhX59K() ? new LNd998w(this.eszJ2B0a, this.aXYSYCVY + 1, eszJ2B0a()) : new LNd998w(this.eszJ2B0a + 1, this.aXYSYCVY, eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;

        public LNd998w(int i10, int i11, int i12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
        }

        public int aXYSYCVY() {
            return this.aXYSYCVY + this.eLbhX59K;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a + this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(LNd998w lNd998w, LNd998w lNd998w2) {
            return lNd998w.eszJ2B0a - lNd998w2.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public final int[] aXYSYCVY;
        public final boolean dUI84;
        public final int[] eLbhX59K;
        public final List eszJ2B0a;
        public final int ivfTYNl;
        public final int osx7Pl0E;
        public final AAnYcst zDWsfFRp;

        public N1vNRFSd(AAnYcst aAnYcst, List list, int[] iArr, int[] iArr2, boolean z10) {
            this.eszJ2B0a = list;
            this.aXYSYCVY = iArr;
            this.eLbhX59K = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.zDWsfFRp = aAnYcst;
            this.ivfTYNl = aAnYcst.getOldListSize();
            this.osx7Pl0E = aAnYcst.getNewListSize();
            this.dUI84 = z10;
            eszJ2B0a();
            osx7Pl0E();
        }

        public static W7Cnq5 oZ7qYn(Collection collection, int i10, boolean z10) {
            W7Cnq5 w7Cnq5;
            Iterator it2 = collection.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    w7Cnq5 = null;
                    break;
                }
                w7Cnq5 = (W7Cnq5) it2.next();
                if (w7Cnq5.eszJ2B0a == i10 && w7Cnq5.eLbhX59K == z10) {
                    it2.remove();
                    break;
                }
            }
            while (it2.hasNext()) {
                W7Cnq5 w7Cnq6 = (W7Cnq5) it2.next();
                if (z10) {
                    w7Cnq6.aXYSYCVY--;
                } else {
                    w7Cnq6.aXYSYCVY++;
                }
            }
            return w7Cnq5;
        }

        public int aXYSYCVY(int i10) {
            if (i10 >= 0 && i10 < this.ivfTYNl) {
                int i11 = this.aXYSYCVY[i10];
                if ((i11 & 15) == 0) {
                    return -1;
                }
                return i11 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i10 + ", old list size = " + this.ivfTYNl);
        }

        public final void dUI84() {
            int iEszJ2B0a = 0;
            for (LNd998w lNd998w : this.eszJ2B0a) {
                while (iEszJ2B0a < lNd998w.eszJ2B0a) {
                    if (this.aXYSYCVY[iEszJ2B0a] == 0) {
                        ivfTYNl(iEszJ2B0a);
                    }
                    iEszJ2B0a++;
                }
                iEszJ2B0a = lNd998w.eszJ2B0a();
            }
        }

        public void eLbhX59K(NUIvmoc nUIvmoc) {
            int i10;
            androidx.recyclerview.widget.N1vNRFSd n1vNRFSd = nUIvmoc instanceof androidx.recyclerview.widget.N1vNRFSd ? (androidx.recyclerview.widget.N1vNRFSd) nUIvmoc : new androidx.recyclerview.widget.N1vNRFSd(nUIvmoc);
            int i11 = this.ivfTYNl;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.ivfTYNl;
            int i13 = this.osx7Pl0E;
            for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
                LNd998w lNd998w = (LNd998w) this.eszJ2B0a.get(size);
                int iEszJ2B0a = lNd998w.eszJ2B0a();
                int iAXYSYCVY = lNd998w.aXYSYCVY();
                while (true) {
                    if (i12 <= iEszJ2B0a) {
                        break;
                    }
                    i12--;
                    int i14 = this.aXYSYCVY[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        W7Cnq5 w7Cnq5OZ7qYn = oZ7qYn(arrayDeque, i15, false);
                        if (w7Cnq5OZ7qYn != null) {
                            int i16 = (i11 - w7Cnq5OZ7qYn.aXYSYCVY) - 1;
                            n1vNRFSd.zDWsfFRp(i12, i16);
                            if ((i14 & 4) != 0) {
                                n1vNRFSd.eLbhX59K(i16, 1, this.zDWsfFRp.getChangePayload(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new W7Cnq5(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        n1vNRFSd.aXYSYCVY(i12, 1);
                        i11--;
                    }
                }
                while (i13 > iAXYSYCVY) {
                    i13--;
                    int i17 = this.eLbhX59K[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        W7Cnq5 w7Cnq5OZ7qYn2 = oZ7qYn(arrayDeque, i18, true);
                        if (w7Cnq5OZ7qYn2 == null) {
                            arrayDeque.add(new W7Cnq5(i13, i11 - i12, false));
                        } else {
                            n1vNRFSd.zDWsfFRp((i11 - w7Cnq5OZ7qYn2.aXYSYCVY) - 1, i12);
                            if ((i17 & 4) != 0) {
                                n1vNRFSd.eLbhX59K(i12, 1, this.zDWsfFRp.getChangePayload(i18, i13));
                            }
                        }
                    } else {
                        n1vNRFSd.eszJ2B0a(i12, 1);
                        i11++;
                    }
                }
                int i19 = lNd998w.eszJ2B0a;
                int i20 = lNd998w.aXYSYCVY;
                for (i10 = 0; i10 < lNd998w.eLbhX59K; i10++) {
                    if ((this.aXYSYCVY[i19] & 15) == 2) {
                        n1vNRFSd.eLbhX59K(i19, 1, this.zDWsfFRp.getChangePayload(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = lNd998w.eszJ2B0a;
                i13 = lNd998w.aXYSYCVY;
            }
            n1vNRFSd.ivfTYNl();
        }

        public final void eszJ2B0a() {
            LNd998w lNd998w = this.eszJ2B0a.isEmpty() ? null : (LNd998w) this.eszJ2B0a.get(0);
            if (lNd998w == null || lNd998w.eszJ2B0a != 0 || lNd998w.aXYSYCVY != 0) {
                this.eszJ2B0a.add(0, new LNd998w(0, 0, 0));
            }
            this.eszJ2B0a.add(new LNd998w(this.ivfTYNl, this.osx7Pl0E, 0));
        }

        public final void ivfTYNl(int i10) {
            int size = this.eszJ2B0a.size();
            int iAXYSYCVY = 0;
            for (int i11 = 0; i11 < size; i11++) {
                LNd998w lNd998w = (LNd998w) this.eszJ2B0a.get(i11);
                while (iAXYSYCVY < lNd998w.aXYSYCVY) {
                    if (this.eLbhX59K[iAXYSYCVY] == 0 && this.zDWsfFRp.areItemsTheSame(i10, iAXYSYCVY)) {
                        int i12 = this.zDWsfFRp.areContentsTheSame(i10, iAXYSYCVY) ? 8 : 4;
                        this.aXYSYCVY[i10] = (iAXYSYCVY << 4) | i12;
                        this.eLbhX59K[iAXYSYCVY] = (i10 << 4) | i12;
                        return;
                    }
                    iAXYSYCVY++;
                }
                iAXYSYCVY = lNd998w.aXYSYCVY();
            }
        }

        public final void osx7Pl0E() {
            for (LNd998w lNd998w : this.eszJ2B0a) {
                for (int i10 = 0; i10 < lNd998w.eLbhX59K; i10++) {
                    int i11 = lNd998w.eszJ2B0a + i10;
                    int i12 = lNd998w.aXYSYCVY + i10;
                    int i13 = this.zDWsfFRp.areContentsTheSame(i11, i12) ? 1 : 2;
                    this.aXYSYCVY[i11] = (i12 << 4) | i13;
                    this.eLbhX59K[i12] = (i11 << 4) | i13;
                }
            }
            if (this.dUI84) {
                dUI84();
            }
        }

        public void zDWsfFRp(RecyclerView.GU39Hcg gU39Hcg) {
            eLbhX59K(new androidx.recyclerview.widget.AAnYcst(gU39Hcg));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final int aXYSYCVY;
        public final int[] eszJ2B0a;

        public RFQ3AA8(int i10) {
            int[] iArr = new int[i10];
            this.eszJ2B0a = iArr;
            this.aXYSYCVY = iArr.length / 2;
        }

        public int aXYSYCVY(int i10) {
            return this.eszJ2B0a[i10 + this.aXYSYCVY];
        }

        public void eLbhX59K(int i10, int i11) {
            this.eszJ2B0a[i10 + this.aXYSYCVY] = i11;
        }

        public int[] eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class W7Cnq5 {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public int eszJ2B0a;

        public W7Cnq5(int i10, int i11, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public abstract boolean areContentsTheSame(Object obj, Object obj2);

        public abstract boolean areItemsTheSame(Object obj, Object obj2);

        public Object getChangePayload(Object obj, Object obj2) {
            return null;
        }
    }

    public static N1vNRFSd aXYSYCVY(AAnYcst aAnYcst) {
        return eLbhX59K(aAnYcst, true);
    }

    public static N1vNRFSd eLbhX59K(AAnYcst aAnYcst, boolean z10) {
        int oldListSize = aAnYcst.getOldListSize();
        int newListSize = aAnYcst.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new GU39Hcg(0, oldListSize, 0, newListSize));
        int i10 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(i10);
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            GU39Hcg gU39Hcg = (GU39Hcg) arrayList2.remove(arrayList2.size() - 1);
            HicDZW hicDZWIvfTYNl = ivfTYNl(gU39Hcg, aAnYcst, rfq3aa8, rfq3aa9);
            if (hicDZWIvfTYNl != null) {
                if (hicDZWIvfTYNl.eszJ2B0a() > 0) {
                    arrayList.add(hicDZWIvfTYNl.zDWsfFRp());
                }
                GU39Hcg gU39Hcg2 = arrayList3.isEmpty() ? new GU39Hcg() : (GU39Hcg) arrayList3.remove(arrayList3.size() - 1);
                gU39Hcg2.eszJ2B0a = gU39Hcg.eszJ2B0a;
                gU39Hcg2.eLbhX59K = gU39Hcg.eLbhX59K;
                gU39Hcg2.aXYSYCVY = hicDZWIvfTYNl.eszJ2B0a;
                gU39Hcg2.zDWsfFRp = hicDZWIvfTYNl.aXYSYCVY;
                arrayList2.add(gU39Hcg2);
                gU39Hcg.aXYSYCVY = gU39Hcg.aXYSYCVY;
                gU39Hcg.zDWsfFRp = gU39Hcg.zDWsfFRp;
                gU39Hcg.eszJ2B0a = hicDZWIvfTYNl.eLbhX59K;
                gU39Hcg.eLbhX59K = hicDZWIvfTYNl.zDWsfFRp;
                arrayList2.add(gU39Hcg);
            } else {
                arrayList3.add(gU39Hcg);
            }
        }
        Collections.sort(arrayList, eszJ2B0a);
        return new N1vNRFSd(aAnYcst, arrayList, rfq3aa8.eszJ2B0a(), rfq3aa9.eszJ2B0a(), z10);
    }

    public static HicDZW eszJ2B0a(GU39Hcg gU39Hcg, AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) {
        int iAXYSYCVY;
        int i11;
        int i12;
        boolean z10 = (gU39Hcg.aXYSYCVY() - gU39Hcg.eszJ2B0a()) % 2 == 0;
        int iAXYSYCVY2 = gU39Hcg.aXYSYCVY() - gU39Hcg.eszJ2B0a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && rfq3aa9.aXYSYCVY(i14 + 1) < rfq3aa9.aXYSYCVY(i14 - 1))) {
                iAXYSYCVY = rfq3aa9.aXYSYCVY(i14 + 1);
                i11 = iAXYSYCVY;
            } else {
                iAXYSYCVY = rfq3aa9.aXYSYCVY(i14 - 1);
                i11 = iAXYSYCVY - 1;
            }
            int i15 = gU39Hcg.zDWsfFRp - ((gU39Hcg.aXYSYCVY - i11) - i14);
            int i16 = (i10 == 0 || i11 != iAXYSYCVY) ? i15 : i15 + 1;
            while (i11 > gU39Hcg.eszJ2B0a && i15 > gU39Hcg.eLbhX59K && aAnYcst.areItemsTheSame(i11 - 1, i15 - 1)) {
                i11--;
                i15--;
            }
            rfq3aa9.eLbhX59K(i14, i11);
            if (z10 && (i12 = iAXYSYCVY2 - i14) >= i13 && i12 <= i10 && rfq3aa8.aXYSYCVY(i12) >= i11) {
                HicDZW hicDZW = new HicDZW();
                hicDZW.eszJ2B0a = i11;
                hicDZW.aXYSYCVY = i15;
                hicDZW.eLbhX59K = iAXYSYCVY;
                hicDZW.zDWsfFRp = i16;
                hicDZW.ivfTYNl = true;
                return hicDZW;
            }
        }
        return null;
    }

    public static HicDZW ivfTYNl(GU39Hcg gU39Hcg, AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (gU39Hcg.aXYSYCVY() >= 1 && gU39Hcg.eszJ2B0a() >= 1) {
            int iAXYSYCVY = ((gU39Hcg.aXYSYCVY() + gU39Hcg.eszJ2B0a()) + 1) / 2;
            rfq3aa8.eLbhX59K(1, gU39Hcg.eszJ2B0a);
            rfq3aa9.eLbhX59K(1, gU39Hcg.aXYSYCVY);
            for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
                HicDZW hicDZWZDWsfFRp = zDWsfFRp(gU39Hcg, aAnYcst, rfq3aa8, rfq3aa9, i10);
                if (hicDZWZDWsfFRp != null) {
                    return hicDZWZDWsfFRp;
                }
                HicDZW hicDZWEszJ2B0a = eszJ2B0a(gU39Hcg, aAnYcst, rfq3aa8, rfq3aa9, i10);
                if (hicDZWEszJ2B0a != null) {
                    return hicDZWEszJ2B0a;
                }
            }
        }
        return null;
    }

    public static HicDZW zDWsfFRp(GU39Hcg gU39Hcg, AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, int i10) {
        int iAXYSYCVY;
        int i11;
        int i12;
        boolean z10 = Math.abs(gU39Hcg.aXYSYCVY() - gU39Hcg.eszJ2B0a()) % 2 == 1;
        int iAXYSYCVY2 = gU39Hcg.aXYSYCVY() - gU39Hcg.eszJ2B0a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && rfq3aa8.aXYSYCVY(i14 + 1) > rfq3aa8.aXYSYCVY(i14 - 1))) {
                iAXYSYCVY = rfq3aa8.aXYSYCVY(i14 + 1);
                i11 = iAXYSYCVY;
            } else {
                iAXYSYCVY = rfq3aa8.aXYSYCVY(i14 - 1);
                i11 = iAXYSYCVY + 1;
            }
            int i15 = (gU39Hcg.eLbhX59K + (i11 - gU39Hcg.eszJ2B0a)) - i14;
            int i16 = (i10 == 0 || i11 != iAXYSYCVY) ? i15 : i15 - 1;
            while (i11 < gU39Hcg.aXYSYCVY && i15 < gU39Hcg.zDWsfFRp && aAnYcst.areItemsTheSame(i11, i15)) {
                i11++;
                i15++;
            }
            rfq3aa8.eLbhX59K(i14, i11);
            if (z10 && (i12 = iAXYSYCVY2 - i14) >= i13 + 1 && i12 <= i10 - 1 && rfq3aa9.aXYSYCVY(i12) <= i11) {
                HicDZW hicDZW = new HicDZW();
                hicDZW.eszJ2B0a = iAXYSYCVY;
                hicDZW.aXYSYCVY = i16;
                hicDZW.eLbhX59K = i11;
                hicDZW.zDWsfFRp = i15;
                hicDZW.ivfTYNl = false;
                return hicDZW;
            }
        }
        return null;
    }
}
