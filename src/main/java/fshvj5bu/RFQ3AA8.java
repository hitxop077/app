package fshvj5bu;

import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 {
    public final LargeJpegImageQuirk eszJ2B0a = (LargeJpegImageQuirk) dlk6iu4x.AAnYcst.aXYSYCVY(LargeJpegImageQuirk.class);

    public static int eszJ2B0a(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            int i11 = i10 + 2;
            int i12 = ((bArr[i11] & UByte.MAX_VALUE) << 8) | (bArr[i10 + 3] & UByte.MAX_VALUE);
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                while (true) {
                    int i13 = i11 + 2;
                    if (i13 > bArr.length) {
                        return -1;
                    }
                    if (bArr[i11] == -1 && bArr[i11 + 1] == -39) {
                        return i13;
                    }
                    i11++;
                }
            } else {
                i10 += i12 + 2;
            }
        }
        return -1;
    }

    public int aXYSYCVY(byte[] bArr) {
        LargeJpegImageQuirk largeJpegImageQuirk = this.eszJ2B0a;
        if (largeJpegImageQuirk == null || !largeJpegImageQuirk.qLLw0g(bArr)) {
            return bArr.length;
        }
        int iEszJ2B0a = eszJ2B0a(bArr);
        return iEszJ2B0a != -1 ? iEszJ2B0a : bArr.length;
    }
}
