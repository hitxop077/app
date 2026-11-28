package f5kfo1;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final Layout eszJ2B0a;
    public char[] ivfTYNl;
    public final int osx7Pl0E;
    public final boolean[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = z10;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "BidiRun(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ", isRtl=" + this.eLbhX59K + ')';
        }
    }

    public UjGBKKw(Layout layout) {
        this.eszJ2B0a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iIndexOf$default = StringsKt.indexOf$default(this.eszJ2B0a.getText(), '\n', length, false, 4, (Object) null);
            length = iIndexOf$default < 0 ? this.eszJ2B0a.getText().length() : iIndexOf$default + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.eszJ2B0a.getText().length());
        this.aXYSYCVY = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(null);
        }
        this.eLbhX59K = arrayList2;
        this.zDWsfFRp = new boolean[this.aXYSYCVY.size()];
        this.osx7Pl0E = this.aXYSYCVY.size();
    }

    public static /* synthetic */ int dUI84(UjGBKKw ujGBKKw, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return ujGBKKw.osx7Pl0E(i10, z10);
    }

    public final float aXYSYCVY(int i10, boolean z10) {
        int iCoerceAtMost = RangesKt.coerceAtMost(i10, this.eszJ2B0a.getLineEnd(this.eszJ2B0a.getLineForOffset(i10)));
        return z10 ? this.eszJ2B0a.getPrimaryHorizontal(iCoerceAtMost) : this.eszJ2B0a.getSecondaryHorizontal(iCoerceAtMost);
    }

    public final float eLbhX59K(int i10, boolean z10, boolean z11) {
        int iQLLw0g = i10;
        if (!z11) {
            return aXYSYCVY(i10, z10);
        }
        int iEszJ2B0a = I1KGSb0S.eszJ2B0a(this.eszJ2B0a, iQLLw0g, z11);
        int lineStart = this.eszJ2B0a.getLineStart(iEszJ2B0a);
        int lineEnd = this.eszJ2B0a.getLineEnd(iEszJ2B0a);
        if (iQLLw0g != lineStart && iQLLw0g != lineEnd) {
            return aXYSYCVY(i10, z10);
        }
        if (iQLLw0g == 0 || iQLLw0g == this.eszJ2B0a.getText().length()) {
            return aXYSYCVY(i10, z10);
        }
        int iOsx7Pl0E = osx7Pl0E(iQLLw0g, z11);
        boolean zZPJpxWz = zPJpxWz(iOsx7Pl0E);
        int iQLLw0g2 = qLLw0g(lineEnd, lineStart);
        int iOZ7qYn = oZ7qYn(iOsx7Pl0E);
        int i11 = lineStart - iOZ7qYn;
        int i12 = iQLLw0g2 - iOZ7qYn;
        Bidi bidiEszJ2B0a = eszJ2B0a(iOsx7Pl0E);
        Bidi bidiCreateLineBidi = bidiEszJ2B0a != null ? bidiEszJ2B0a.createLineBidi(i11, i12) : null;
        boolean z12 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.eszJ2B0a.isRtlCharAt(lineStart);
            if (z10 || zZPJpxWz == zIsRtlCharAt) {
                zZPJpxWz = !zZPJpxWz;
            }
            if (iQLLw0g == lineStart) {
                z12 = zZPJpxWz;
            } else if (!zZPJpxWz) {
                z12 = true;
            }
            Layout layout = this.eszJ2B0a;
            return z12 ? layout.getLineLeft(iEszJ2B0a) : layout.getLineRight(iEszJ2B0a);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        MY3jR[] mY3jRArr = new MY3jR[runCount];
        for (int i13 = 0; i13 < runCount; i13++) {
            mY3jRArr[i13] = new MY3jR(bidiCreateLineBidi.getRunStart(i13) + lineStart, bidiCreateLineBidi.getRunLimit(i13) + lineStart, bidiCreateLineBidi.getRunLevel(i13) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i14 = 0; i14 < runCount2; i14++) {
            bArr[i14] = (byte) bidiCreateLineBidi.getRunLevel(i14);
        }
        Bidi.reorderVisually(bArr, 0, mY3jRArr, 0, runCount);
        int i15 = -1;
        if (iQLLw0g == lineStart) {
            for (int i16 = 0; i16 < runCount; i16++) {
                if (mY3jRArr[i16].aXYSYCVY() == iQLLw0g) {
                    i15 = i16;
                    break;
                }
            }
            MY3jR mY3jR = mY3jRArr[i15];
            if (z10 || zZPJpxWz == mY3jR.eLbhX59K()) {
                zZPJpxWz = !zZPJpxWz;
            }
            if (i15 == 0 && zZPJpxWz) {
                return this.eszJ2B0a.getLineLeft(iEszJ2B0a);
            }
            if (i15 != ArraysKt.getLastIndex(mY3jRArr) || zZPJpxWz) {
                return zZPJpxWz ? this.eszJ2B0a.getPrimaryHorizontal(mY3jRArr[i15 - 1].aXYSYCVY()) : this.eszJ2B0a.getPrimaryHorizontal(mY3jRArr[i15 + 1].aXYSYCVY());
            }
            return this.eszJ2B0a.getLineRight(iEszJ2B0a);
        }
        if (iQLLw0g > iQLLw0g2) {
            iQLLw0g = qLLw0g(iQLLw0g, lineStart);
        }
        for (int i17 = 0; i17 < runCount; i17++) {
            if (mY3jRArr[i17].eszJ2B0a() == iQLLw0g) {
                i15 = i17;
                break;
            }
        }
        MY3jR mY3jR2 = mY3jRArr[i15];
        if (!z10 && zZPJpxWz != mY3jR2.eLbhX59K()) {
            zZPJpxWz = !zZPJpxWz;
        }
        if (i15 == 0 && zZPJpxWz) {
            return this.eszJ2B0a.getLineLeft(iEszJ2B0a);
        }
        if (i15 != ArraysKt.getLastIndex(mY3jRArr) || zZPJpxWz) {
            return zZPJpxWz ? this.eszJ2B0a.getPrimaryHorizontal(mY3jRArr[i15 - 1].eszJ2B0a()) : this.eszJ2B0a.getPrimaryHorizontal(mY3jRArr[i15 + 1].eszJ2B0a());
        }
        return this.eszJ2B0a.getLineRight(iEszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    public final Bidi eszJ2B0a(int i10) {
        Bidi bidi;
        if (this.zDWsfFRp[i10]) {
            return (Bidi) this.eLbhX59K.get(i10);
        }
        int iIntValue = i10 == 0 ? 0 : ((Number) this.aXYSYCVY.get(i10 - 1)).intValue();
        int iIntValue2 = ((Number) this.aXYSYCVY.get(i10)).intValue();
        int i11 = iIntValue2 - iIntValue;
        char[] cArr = this.ivfTYNl;
        if (cArr == null || cArr.length < i11) {
            cArr = new char[i11];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.eszJ2B0a.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i11)) {
            bidi = new Bidi(cArr2, 0, null, 0, i11, zPJpxWz(i10) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        this.eLbhX59K.set(i10, bidi);
        this.zDWsfFRp[i10] = true;
        if (bidi != null) {
            char[] cArr3 = this.ivfTYNl;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.ivfTYNl = cArr2;
        return bidi;
    }

    public final int ivfTYNl(int i10) {
        return qLLw0g(this.eszJ2B0a.getLineEnd(i10), this.eszJ2B0a.getLineStart(i10));
    }

    public final int oZ7qYn(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) this.aXYSYCVY.get(i10 - 1)).intValue();
    }

    public final int osx7Pl0E(int i10, boolean z10) {
        int iBinarySearch$default = CollectionsKt.binarySearch$default(this.aXYSYCVY, Integer.valueOf(i10), 0, 0, 6, (Object) null);
        int i11 = iBinarySearch$default < 0 ? -(iBinarySearch$default + 1) : iBinarySearch$default + 1;
        if (z10 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) this.aXYSYCVY.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public final int qLLw0g(int i10, int i11) {
        while (i10 > i11 && rjljd6i(this.eszJ2B0a.getText().charAt(i10 - 1))) {
            i10--;
        }
        return i10;
    }

    public final boolean rjljd6i(char c10) {
        if (c10 == ' ' || c10 == '\n' || c10 == 5760) {
            return true;
        }
        return (Intrinsics.compare((int) c10, 8192) >= 0 && Intrinsics.compare((int) c10, 8202) <= 0 && c10 != 8199) || c10 == 8287 || c10 == 12288;
    }

    public final MY3jR[] zDWsfFRp(int i10) {
        Bidi bidiCreateLineBidi;
        int lineStart = this.eszJ2B0a.getLineStart(i10);
        int lineEnd = this.eszJ2B0a.getLineEnd(i10);
        int iDUI84 = dUI84(this, lineStart, false, 2, null);
        int iOZ7qYn = oZ7qYn(iDUI84);
        int i11 = lineStart - iOZ7qYn;
        int i12 = lineEnd - iOZ7qYn;
        Bidi bidiEszJ2B0a = eszJ2B0a(iDUI84);
        if (bidiEszJ2B0a == null || (bidiCreateLineBidi = bidiEszJ2B0a.createLineBidi(i11, i12)) == null) {
            return new MY3jR[]{new MY3jR(lineStart, lineEnd, this.eszJ2B0a.isRtlCharAt(lineStart))};
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        MY3jR[] mY3jRArr = new MY3jR[runCount];
        for (int i13 = 0; i13 < runCount; i13++) {
            int runStart = bidiCreateLineBidi.getRunStart(i13) + lineStart;
            int runLimit = bidiCreateLineBidi.getRunLimit(i13) + lineStart;
            boolean z10 = true;
            if (bidiCreateLineBidi.getRunLevel(i13) % 2 != 1) {
                z10 = false;
            }
            mY3jRArr[i13] = new MY3jR(runStart, runLimit, z10);
        }
        return mY3jRArr;
    }

    public final boolean zPJpxWz(int i10) {
        return this.eszJ2B0a.getParagraphDirection(this.eszJ2B0a.getLineForOffset(oZ7qYn(i10))) == -1;
    }
}
