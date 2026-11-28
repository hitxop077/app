package com.google.android.gms.internal.fido;

import java.io.IOException;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends PGzD6265 {
    public IMpOqqn(String str, String str2, Character ch2) {
        LksRT6 lksRT6 = new LksRT6(str, str2.toCharArray());
        super(lksRT6, ch2);
        JQAVH.eLbhX59K(lksRT6.aXYSYCVY.length == 64);
    }

    @Override // com.google.android.gms.internal.fido.PGzD6265, com.google.android.gms.internal.fido.AliKj1I
    public final void eszJ2B0a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        JQAVH.ivfTYNl(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = bArr[i12] & UByte.MAX_VALUE;
            int i15 = ((bArr[i12 + 1] & UByte.MAX_VALUE) << 8) | (i14 << 16) | (bArr[i12 + 2] & UByte.MAX_VALUE);
            appendable.append(this.osx7Pl0E.eszJ2B0a(i15 >>> 18));
            appendable.append(this.osx7Pl0E.eszJ2B0a((i15 >>> 12) & 63));
            appendable.append(this.osx7Pl0E.eszJ2B0a((i15 >>> 6) & 63));
            appendable.append(this.osx7Pl0E.eszJ2B0a(i15 & 63));
            i12 += 3;
        }
        if (i12 < i11) {
            ivfTYNl(appendable, bArr, i12, i11 - i12);
        }
    }
}
