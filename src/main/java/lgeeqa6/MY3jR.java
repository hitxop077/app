package lgeeqa6;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.jvm.internal.IntCompanionObject;
import p497q7.SFMiYa;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final Comparator dUI84 = new C1546MY3jR();
    public final int[] aXYSYCVY;
    public final List eLbhX59K;
    public final int[] eszJ2B0a;
    public final lgeeqa6.AAnYcst.RFQ3AA8[] ivfTYNl;
    public final float[] osx7Pl0E = new float[3];
    public final TimingLogger zDWsfFRp = null;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public int aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int rjljd6i;
        public int zDWsfFRp;

        public AAnYcst(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            eLbhX59K();
        }

        public final int aXYSYCVY() {
            int iOsx7Pl0E = osx7Pl0E();
            MY3jR mY3jR = MY3jR.this;
            int[] iArr = mY3jR.eszJ2B0a;
            int[] iArr2 = mY3jR.aXYSYCVY;
            MY3jR.ivfTYNl(iArr, iOsx7Pl0E, this.eszJ2B0a, this.aXYSYCVY);
            Arrays.sort(iArr, this.eszJ2B0a, this.aXYSYCVY + 1);
            MY3jR.ivfTYNl(iArr, iOsx7Pl0E, this.eszJ2B0a, this.aXYSYCVY);
            int i10 = this.eLbhX59K / 2;
            int i11 = this.eszJ2B0a;
            int i12 = 0;
            while (true) {
                int i13 = this.aXYSYCVY;
                if (i11 > i13) {
                    return this.eszJ2B0a;
                }
                i12 += iArr2[iArr[i11]];
                if (i12 >= i10) {
                    return Math.min(i13 - 1, i11);
                }
                i11++;
            }
        }

        public final int dUI84() {
            return ((this.ivfTYNl - this.zDWsfFRp) + 1) * ((this.dUI84 - this.osx7Pl0E) + 1) * ((this.rjljd6i - this.oZ7qYn) + 1);
        }

        public final void eLbhX59K() {
            MY3jR mY3jR = MY3jR.this;
            int[] iArr = mY3jR.eszJ2B0a;
            int[] iArr2 = mY3jR.aXYSYCVY;
            int i10 = IntCompanionObject.MAX_VALUE;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE;
            int i14 = 0;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MAX_VALUE;
            for (int i17 = this.eszJ2B0a; i17 <= this.aXYSYCVY; i17++) {
                int i18 = iArr[i17];
                i14 += iArr2[i18];
                int iQLLw0g = MY3jR.qLLw0g(i18);
                int iZPJpxWz = MY3jR.zPJpxWz(i18);
                int iRjljd6i = MY3jR.rjljd6i(i18);
                if (iQLLw0g > i11) {
                    i11 = iQLLw0g;
                }
                if (iQLLw0g < i10) {
                    i10 = iQLLw0g;
                }
                if (iZPJpxWz > i12) {
                    i12 = iZPJpxWz;
                }
                if (iZPJpxWz < i15) {
                    i15 = iZPJpxWz;
                }
                if (iRjljd6i > i13) {
                    i13 = iRjljd6i;
                }
                if (iRjljd6i < i16) {
                    i16 = iRjljd6i;
                }
            }
            this.zDWsfFRp = i10;
            this.ivfTYNl = i11;
            this.osx7Pl0E = i15;
            this.dUI84 = i12;
            this.oZ7qYn = i16;
            this.rjljd6i = i13;
            this.eLbhX59K = i14;
        }

        public final boolean eszJ2B0a() {
            return ivfTYNl() > 1;
        }

        public final int ivfTYNl() {
            return (this.aXYSYCVY + 1) - this.eszJ2B0a;
        }

        public final AAnYcst oZ7qYn() {
            if (!eszJ2B0a()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iAXYSYCVY = aXYSYCVY();
            AAnYcst aAnYcst = MY3jR.this.new AAnYcst(iAXYSYCVY + 1, this.aXYSYCVY);
            this.aXYSYCVY = iAXYSYCVY;
            eLbhX59K();
            return aAnYcst;
        }

        public final int osx7Pl0E() {
            int i10 = this.ivfTYNl - this.zDWsfFRp;
            int i11 = this.dUI84 - this.osx7Pl0E;
            int i12 = this.rjljd6i - this.oZ7qYn;
            if (i10 < i11 || i10 < i12) {
                return (i11 < i10 || i11 < i12) ? -1 : -2;
            }
            return -3;
        }

        public final lgeeqa6.AAnYcst.LNd998w zDWsfFRp() {
            MY3jR mY3jR = MY3jR.this;
            int[] iArr = mY3jR.eszJ2B0a;
            int[] iArr2 = mY3jR.aXYSYCVY;
            int iQLLw0g = 0;
            int i10 = 0;
            int iZPJpxWz = 0;
            int iRjljd6i = 0;
            for (int i11 = this.eszJ2B0a; i11 <= this.aXYSYCVY; i11++) {
                int i12 = iArr[i11];
                int i13 = iArr2[i12];
                i10 += i13;
                iQLLw0g += MY3jR.qLLw0g(i12) * i13;
                iZPJpxWz += MY3jR.zPJpxWz(i12) * i13;
                iRjljd6i += i13 * MY3jR.rjljd6i(i12);
            }
            float f10 = i10;
            return new lgeeqa6.AAnYcst.LNd998w(MY3jR.aXYSYCVY(Math.round(iQLLw0g / f10), Math.round(iZPJpxWz / f10), Math.round(iRjljd6i / f10)), i10);
        }
    }

    /* JADX INFO: renamed from: lgeeqa6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1546MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
            return aAnYcst2.dUI84() - aAnYcst.dUI84();
        }
    }

    public MY3jR(int[] iArr, int i10, lgeeqa6.AAnYcst.RFQ3AA8[] rfq3aa8Arr) {
        this.ivfTYNl = rfq3aa8Arr;
        int[] iArr2 = new int[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE];
        this.aXYSYCVY = iArr2;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int iDUI84 = dUI84(iArr[i11]);
            iArr[i11] = iDUI84;
            iArr2[iDUI84] = iArr2[iDUI84] + 1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 32768; i13++) {
            if (iArr2[i13] > 0 && q1ORKN(i13)) {
                iArr2[i13] = 0;
            }
            if (iArr2[i13] > 0) {
                i12++;
            }
        }
        int[] iArr3 = new int[i12];
        this.eszJ2B0a = iArr3;
        int i14 = 0;
        for (int i15 = 0; i15 < 32768; i15++) {
            if (iArr2[i15] > 0) {
                iArr3[i14] = i15;
                i14++;
            }
        }
        if (i12 > i10) {
            this.eLbhX59K = oZ7qYn(i10);
            return;
        }
        this.eLbhX59K = new ArrayList();
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = iArr3[i16];
            this.eLbhX59K.add(new lgeeqa6.AAnYcst.LNd998w(eszJ2B0a(i17), iArr2[i17]));
        }
    }

    public static int aXYSYCVY(int i10, int i11, int i12) {
        return Color.rgb(osx7Pl0E(i10, 5, 8), osx7Pl0E(i11, 5, 8), osx7Pl0E(i12, 5, 8));
    }

    public static int dUI84(int i10) {
        return osx7Pl0E(Color.blue(i10), 8, 5) | (osx7Pl0E(Color.red(i10), 8, 5) << 10) | (osx7Pl0E(Color.green(i10), 8, 5) << 5);
    }

    public static int eszJ2B0a(int i10) {
        return aXYSYCVY(qLLw0g(i10), zPJpxWz(i10), rjljd6i(i10));
    }

    public static void ivfTYNl(int[] iArr, int i10, int i11, int i12) {
        if (i10 == -2) {
            while (i11 <= i12) {
                int i13 = iArr[i11];
                iArr[i11] = rjljd6i(i13) | (zPJpxWz(i13) << 10) | (qLLw0g(i13) << 5);
                i11++;
            }
            return;
        }
        if (i10 != -1) {
            return;
        }
        while (i11 <= i12) {
            int i14 = iArr[i11];
            iArr[i11] = qLLw0g(i14) | (rjljd6i(i14) << 10) | (zPJpxWz(i14) << 5);
            i11++;
        }
    }

    public static int osx7Pl0E(int i10, int i11, int i12) {
        return (i12 > i11 ? i10 << (i12 - i11) : i10 >> (i11 - i12)) & ((1 << i12) - 1);
    }

    public static int qLLw0g(int i10) {
        return (i10 >> 10) & 31;
    }

    public static int rjljd6i(int i10) {
        return i10 & 31;
    }

    public static int zPJpxWz(int i10) {
        return (i10 >> 5) & 31;
    }

    public final List eLbhX59K(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            lgeeqa6.AAnYcst.LNd998w lNd998wZDWsfFRp = ((AAnYcst) it2.next()).zDWsfFRp();
            if (!uYRSwDm(lNd998wZDWsfFRp)) {
                arrayList.add(lNd998wZDWsfFRp);
            }
        }
        return arrayList;
    }

    public final List oZ7qYn(int i10) {
        PriorityQueue priorityQueue = new PriorityQueue(i10, dUI84);
        priorityQueue.offer(new AAnYcst(0, this.eszJ2B0a.length - 1));
        yxejkub(priorityQueue, i10);
        return eLbhX59K(priorityQueue);
    }

    public final boolean q1ORKN(int i10) {
        int iEszJ2B0a = eszJ2B0a(i10);
        LNd998w.oZ7qYn(iEszJ2B0a, this.osx7Pl0E);
        return uTIfLNK0(iEszJ2B0a, this.osx7Pl0E);
    }

    public final boolean uTIfLNK0(int i10, float[] fArr) {
        lgeeqa6.AAnYcst.RFQ3AA8[] rfq3aa8Arr = this.ivfTYNl;
        if (rfq3aa8Arr != null && rfq3aa8Arr.length > 0) {
            int length = rfq3aa8Arr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (!this.ivfTYNl[i11].eszJ2B0a(i10, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean uYRSwDm(lgeeqa6.AAnYcst.LNd998w lNd998w) {
        return uTIfLNK0(lNd998w.ivfTYNl(), lNd998w.eLbhX59K());
    }

    public final void yxejkub(PriorityQueue priorityQueue, int i10) {
        AAnYcst aAnYcst;
        while (priorityQueue.size() < i10 && (aAnYcst = (AAnYcst) priorityQueue.poll()) != null && aAnYcst.eszJ2B0a()) {
            priorityQueue.offer(aAnYcst.oZ7qYn());
            priorityQueue.offer(aAnYcst);
        }
    }

    public List zDWsfFRp() {
        return this.eLbhX59K;
    }
}
