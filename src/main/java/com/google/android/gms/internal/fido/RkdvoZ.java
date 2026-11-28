package com.google.android.gms.internal.fido;

import java.io.IOException;
import kotlin.UByte;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ extends PGzD6265 {
    public final char[] oZ7qYn;

    public RkdvoZ(String str, String str2) {
        LksRT6 lksRT6 = new LksRT6("base16()", "0123456789ABCDEF".toCharArray());
        super(lksRT6, null);
        this.oZ7qYn = new char[ConstantsKt.MINIMUM_BLOCK_SIZE];
        JQAVH.eLbhX59K(lksRT6.aXYSYCVY.length == 16);
        for (int i10 = 0; i10 < 256; i10++) {
            this.oZ7qYn[i10] = lksRT6.eszJ2B0a(i10 >>> 4);
            this.oZ7qYn[i10 | 256] = lksRT6.eszJ2B0a(i10 & 15);
        }
    }

    @Override // com.google.android.gms.internal.fido.PGzD6265, com.google.android.gms.internal.fido.AliKj1I
    public final void eszJ2B0a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        JQAVH.ivfTYNl(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & UByte.MAX_VALUE;
            appendable.append(this.oZ7qYn[i13]);
            appendable.append(this.oZ7qYn[i13 | 256]);
        }
    }
}
