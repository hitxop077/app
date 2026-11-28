package androidx.compose.ui.text.input;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public char[] aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public int zDWsfFRp;

    public U080F(char[] cArr, int i10, int i11) {
        this.eszJ2B0a = cArr.length;
        this.aXYSYCVY = cArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
    }

    public final void aXYSYCVY(int i10, int i11) {
        int i12 = this.eLbhX59K;
        if (i10 < i12 && i11 <= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.aXYSYCVY;
            ArraysKt.copyInto(cArr, cArr, this.zDWsfFRp - i13, i11, i12);
            this.eLbhX59K = i10;
            this.zDWsfFRp -= i13;
            return;
        }
        if (i10 < i12 && i11 >= i12) {
            this.zDWsfFRp = i11 + eLbhX59K();
            this.eLbhX59K = i10;
            return;
        }
        int iELbhX59K = i10 + eLbhX59K();
        int iELbhX59K2 = i11 + eLbhX59K();
        int i14 = this.zDWsfFRp;
        char[] cArr2 = this.aXYSYCVY;
        ArraysKt.copyInto(cArr2, cArr2, this.eLbhX59K, i14, iELbhX59K);
        this.eLbhX59K += iELbhX59K - i14;
        this.zDWsfFRp = iELbhX59K2;
    }

    public final void dUI84(int i10, int i11, String str) {
        osx7Pl0E(str.length() - (i11 - i10));
        aXYSYCVY(i10, i11);
        VI3TfJlk.aXYSYCVY(str, this.aXYSYCVY, this.eLbhX59K);
        this.eLbhX59K += str.length();
    }

    public final int eLbhX59K() {
        return this.zDWsfFRp - this.eLbhX59K;
    }

    public final void eszJ2B0a(StringBuilder sb2) {
        sb2.append(this.aXYSYCVY, 0, this.eLbhX59K);
        Intrinsics.checkNotNullExpressionValue(sb2, "this.append(value, start…x, endIndex - startIndex)");
        char[] cArr = this.aXYSYCVY;
        int i10 = this.zDWsfFRp;
        sb2.append(cArr, i10, this.eszJ2B0a - i10);
        Intrinsics.checkNotNullExpressionValue(sb2, "this.append(value, start…x, endIndex - startIndex)");
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a - eLbhX59K();
    }

    public final void osx7Pl0E(int i10) {
        if (i10 <= eLbhX59K()) {
            return;
        }
        int iELbhX59K = i10 - eLbhX59K();
        int i11 = this.eszJ2B0a;
        do {
            i11 *= 2;
        } while (i11 - this.eszJ2B0a < iELbhX59K);
        char[] cArr = new char[i11];
        ArraysKt.copyInto(this.aXYSYCVY, cArr, 0, 0, this.eLbhX59K);
        int i12 = this.eszJ2B0a;
        int i13 = this.zDWsfFRp;
        int i14 = i12 - i13;
        int i15 = i11 - i14;
        ArraysKt.copyInto(this.aXYSYCVY, cArr, i15, i13, i14 + i13);
        this.aXYSYCVY = cArr;
        this.eszJ2B0a = i11;
        this.zDWsfFRp = i15;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb2);
        return sb2.toString();
    }

    public final char zDWsfFRp(int i10) {
        int i11 = this.eLbhX59K;
        return i10 < i11 ? this.aXYSYCVY[i10] : this.aXYSYCVY[(i10 - i11) + this.zDWsfFRp];
    }
}
