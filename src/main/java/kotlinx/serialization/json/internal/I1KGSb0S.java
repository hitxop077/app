package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class I1KGSb0S implements XR9Xco {
    public int aXYSYCVY;
    public char[] eszJ2B0a = Lx1jI.eLbhX59K.zDWsfFRp();

    @Override // kotlinx.serialization.json.internal.XR9Xco
    public void aXYSYCVY(char c10) {
        osx7Pl0E(1);
        char[] cArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        cArr[i10] = c10;
    }

    public final int dUI84(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.eszJ2B0a;
        if (cArr.length <= i12) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.coerceAtLeast(i12, i10 * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = cArrCopyOf;
        }
        return i10;
    }

    @Override // kotlinx.serialization.json.internal.XR9Xco
    public void eLbhX59K(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        osx7Pl0E(text.length() + 2);
        char[] cArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        cArr[i10] = Typography.quote;
        int length = text.length();
        text.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < VX4rr.eszJ2B0a().length && VX4rr.eszJ2B0a()[c10] != 0) {
                ivfTYNl(i13 - i11, i13, text);
                return;
            }
        }
        cArr[i12] = Typography.quote;
        this.aXYSYCVY = i12 + 1;
    }

    @Override // kotlinx.serialization.json.internal.XR9Xco
    public void eszJ2B0a(long j10) {
        zDWsfFRp(String.valueOf(j10));
    }

    public final void ivfTYNl(int i10, int i11, String str) {
        byte b10;
        int length = str.length();
        while (i10 < length) {
            int iDUI84 = dUI84(i11, 2);
            char cCharAt = str.charAt(i10);
            if (cCharAt >= VX4rr.eszJ2B0a().length || (b10 = VX4rr.eszJ2B0a()[cCharAt]) == 0) {
                int i12 = iDUI84 + 1;
                this.eszJ2B0a[iDUI84] = cCharAt;
                i11 = i12;
            } else if (b10 == 1) {
                String str2 = VX4rr.aXYSYCVY()[cCharAt];
                Intrinsics.checkNotNull(str2);
                int iDUI85 = dUI84(iDUI84, str2.length());
                str2.getChars(0, str2.length(), this.eszJ2B0a, iDUI85);
                i11 = iDUI85 + str2.length();
                this.aXYSYCVY = i11;
            } else {
                char[] cArr = this.eszJ2B0a;
                cArr[iDUI84] = '\\';
                cArr[iDUI84 + 1] = (char) b10;
                i11 = iDUI84 + 2;
                this.aXYSYCVY = i11;
            }
            i10++;
        }
        int iDUI86 = dUI84(i11, 1);
        this.eszJ2B0a[iDUI86] = Typography.quote;
        this.aXYSYCVY = iDUI86 + 1;
    }

    public void oZ7qYn() {
        Lx1jI.eLbhX59K.eLbhX59K(this.eszJ2B0a);
    }

    public final void osx7Pl0E(int i10) {
        dUI84(this.aXYSYCVY, i10);
    }

    public String toString() {
        return new String(this.eszJ2B0a, 0, this.aXYSYCVY);
    }

    @Override // kotlinx.serialization.json.internal.XR9Xco
    public void zDWsfFRp(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        osx7Pl0E(length);
        text.getChars(0, text.length(), this.eszJ2B0a, this.aXYSYCVY);
        this.aXYSYCVY += length;
    }
}
