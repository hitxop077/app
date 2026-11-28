package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AliKj1I {
    public static final AliKj1I eszJ2B0a = new IMpOqqn("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final AliKj1I aXYSYCVY = new IMpOqqn("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    public static final AliKj1I eLbhX59K = new PGzD6265("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    public static final AliKj1I zDWsfFRp = new PGzD6265("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    public static final AliKj1I ivfTYNl = new RkdvoZ("base16()", "0123456789ABCDEF");

    public static AliKj1I eLbhX59K() {
        return ivfTYNl;
    }

    public abstract int aXYSYCVY(int i10);

    public abstract void eszJ2B0a(Appendable appendable, byte[] bArr, int i10, int i11);

    public final String zDWsfFRp(byte[] bArr, int i10, int i11) {
        JQAVH.ivfTYNl(0, i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(aXYSYCVY(i11));
        try {
            eszJ2B0a(sb2, bArr, 0, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
