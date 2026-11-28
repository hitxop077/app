package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J {
    public final ArrayList aXYSYCVY;
    public final List dUI84;
    public int eLbhX59K;
    public final JQAVH eszJ2B0a;
    public int ivfTYNl;
    public List oZ7qYn;
    public int osx7Pl0E;
    public int rjljd6i;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Gyx10a {
        public static int aXYSYCVY;
        public static int eLbhX59K;
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public void aXYSYCVY(int i10) {
            aXYSYCVY = i10;
        }

        public void eLbhX59K(int i10) {
            eLbhX59K = i10;
        }

        @Override // androidx.compose.foundation.lazy.grid.Gyx10a
        public int eszJ2B0a() {
            return eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ int $itemIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(int i10) {
            super(1);
            this.$itemIndex = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Integer invoke(MY3jR mY3jR) {
            return Integer.valueOf(mY3jR.eszJ2B0a() - this.$itemIndex);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final List aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, List list) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = list;
        }

        public final List aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public Qq2TyU2J(JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        arrayList.add(new MY3jR(i10, i10, 2, null));
        this.aXYSYCVY = arrayList;
        this.osx7Pl0E = -1;
        this.dUI84 = new ArrayList();
        this.oZ7qYn = CollectionsKt.emptyList();
    }

    public final List aXYSYCVY(int i10) {
        if (i10 == this.oZ7qYn.size()) {
            return this.oZ7qYn;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(EY5bX.eszJ2B0a(1)));
        }
        this.oZ7qYn = arrayList;
        return arrayList;
    }

    public final void dUI84() {
        this.aXYSYCVY.clear();
        int i10 = 0;
        this.aXYSYCVY.add(new MY3jR(i10, i10, 2, null));
        this.eLbhX59K = 0;
        this.zDWsfFRp = 0;
        this.ivfTYNl = 0;
        this.osx7Pl0E = -1;
        this.dUI84.clear();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    public final RFQ3AA8 eLbhX59K(int i10) {
        int i11;
        boolean z10;
        int i12;
        int i13;
        if (!this.eszJ2B0a.yxejkub()) {
            int i14 = i10 * this.rjljd6i;
            return new RFQ3AA8(i14, aXYSYCVY(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.rjljd6i, osx7Pl0E() - i14), 0)));
        }
        int iMin = Math.min(i10 / eszJ2B0a(), this.aXYSYCVY.size() - 1);
        int iEszJ2B0a = eszJ2B0a() * iMin;
        int iEszJ2B0a2 = ((MY3jR) this.aXYSYCVY.get(iMin)).eszJ2B0a();
        int iAXYSYCVY = ((MY3jR) this.aXYSYCVY.get(iMin)).aXYSYCVY();
        int i15 = this.eLbhX59K;
        if (iEszJ2B0a <= i15 && i15 <= i10) {
            iEszJ2B0a2 = this.zDWsfFRp;
            iAXYSYCVY = this.ivfTYNl;
            iEszJ2B0a = i15;
        } else if (iMin == this.osx7Pl0E && (i11 = i10 - iEszJ2B0a) < this.dUI84.size()) {
            iEszJ2B0a2 = ((Number) this.dUI84.get(i11)).intValue();
            iEszJ2B0a = i10;
            iAXYSYCVY = 0;
        }
        if (iEszJ2B0a % eszJ2B0a() == 0) {
            int i16 = i10 - iEszJ2B0a;
            z10 = 2 <= i16 && i16 < eszJ2B0a();
        }
        if (z10) {
            this.osx7Pl0E = iMin;
            this.dUI84.clear();
        }
        if (iEszJ2B0a > i10) {
            throw new IllegalStateException("currentLine > lineIndex");
        }
        while (iEszJ2B0a < i10 && iEszJ2B0a2 < osx7Pl0E()) {
            if (z10) {
                this.dUI84.add(Integer.valueOf(iEszJ2B0a2));
            }
            int i17 = 0;
            while (i17 < this.rjljd6i && iEszJ2B0a2 < osx7Pl0E()) {
                if (iAXYSYCVY == 0) {
                    i13 = iAXYSYCVY;
                    iAXYSYCVY = rjljd6i(iEszJ2B0a2, this.rjljd6i - i17);
                } else {
                    i13 = 0;
                }
                i17 += iAXYSYCVY;
                if (i17 > this.rjljd6i) {
                    break;
                }
                iEszJ2B0a2++;
                iAXYSYCVY = i13;
            }
            iEszJ2B0a++;
            if (iEszJ2B0a % eszJ2B0a() == 0 && iEszJ2B0a2 < osx7Pl0E()) {
                if (this.aXYSYCVY.size() != iEszJ2B0a / eszJ2B0a()) {
                    throw new IllegalStateException("invalid starting point");
                }
                this.aXYSYCVY.add(new MY3jR(iEszJ2B0a2, iAXYSYCVY));
            }
        }
        this.eLbhX59K = i10;
        this.zDWsfFRp = iEszJ2B0a2;
        this.ivfTYNl = iAXYSYCVY;
        ArrayList arrayList = new ArrayList();
        int i18 = 0;
        int i19 = iEszJ2B0a2;
        while (i18 < this.rjljd6i && i19 < osx7Pl0E()) {
            if (iAXYSYCVY == 0) {
                int i20 = iAXYSYCVY;
                iAXYSYCVY = rjljd6i(i19, this.rjljd6i - i18);
                i12 = i20;
            } else {
                i12 = 0;
            }
            i18 += iAXYSYCVY;
            if (i18 > this.rjljd6i) {
                break;
            }
            i19++;
            arrayList.add(androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(EY5bX.eszJ2B0a(iAXYSYCVY)));
            iAXYSYCVY = i12;
        }
        return new RFQ3AA8(iEszJ2B0a2, arrayList);
    }

    public final int eszJ2B0a() {
        return ((int) Math.sqrt((((double) osx7Pl0E()) * 1.0d) / ((double) this.rjljd6i))) + 1;
    }

    public final int ivfTYNl() {
        return this.rjljd6i;
    }

    public final void oZ7qYn(int i10) {
        if (i10 != this.rjljd6i) {
            this.rjljd6i = i10;
            dUI84();
        }
    }

    public final int osx7Pl0E() {
        return this.eszJ2B0a.q1ORKN().aXYSYCVY();
    }

    public final int rjljd6i(int i10, int i11) {
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        aAnYcst.aXYSYCVY(i11);
        aAnYcst.eLbhX59K(this.rjljd6i);
        androidx.compose.foundation.lazy.layout.LNd998w.MY3jR mY3jR = this.eszJ2B0a.q1ORKN().get(i10);
        return androidx.compose.foundation.lazy.grid.RFQ3AA8.zDWsfFRp(((androidx.compose.foundation.lazy.grid.RFQ3AA8) ((HicDZW) mY3jR.eLbhX59K()).aXYSYCVY().invoke(aAnYcst, Integer.valueOf(i10 - mY3jR.aXYSYCVY()))).dUI84());
    }

    public final int zDWsfFRp(int i10) {
        int i11 = 0;
        if (osx7Pl0E() <= 0) {
            return 0;
        }
        if (i10 >= osx7Pl0E()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if (!this.eszJ2B0a.yxejkub()) {
            return i10 / this.rjljd6i;
        }
        int iBinarySearch$default = CollectionsKt.binarySearch$default(this.aXYSYCVY, 0, 0, new LNd998w(i10), 3, (Object) null);
        int i12 = 2;
        if (iBinarySearch$default < 0) {
            iBinarySearch$default = (-iBinarySearch$default) - 2;
        }
        int iEszJ2B0a = eszJ2B0a() * iBinarySearch$default;
        int iEszJ2B0a2 = ((MY3jR) this.aXYSYCVY.get(iBinarySearch$default)).eszJ2B0a();
        if (iEszJ2B0a2 > i10) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int i13 = 0;
        while (true) {
            if (iEszJ2B0a2 >= i10) {
                break;
            }
            int i14 = iEszJ2B0a2 + 1;
            int iRjljd6i = rjljd6i(iEszJ2B0a2, this.rjljd6i - i13);
            i13 += iRjljd6i;
            int i15 = this.rjljd6i;
            if (i13 >= i15) {
                if (i13 == i15) {
                    iEszJ2B0a++;
                    i13 = 0;
                } else {
                    iEszJ2B0a++;
                    i13 = iRjljd6i;
                }
            }
            if (iEszJ2B0a % eszJ2B0a() == 0 && iEszJ2B0a / eszJ2B0a() >= this.aXYSYCVY.size()) {
                this.aXYSYCVY.add(new MY3jR(i14 - (i13 <= 0 ? 0 : 1), i11, i12, null));
            }
            iEszJ2B0a2 = i14;
        }
        return i13 + rjljd6i(i10, this.rjljd6i - i13) > this.rjljd6i ? iEszJ2B0a + 1 : iEszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i12 & 2) != 0 ? 0 : i11);
        }
    }
}
