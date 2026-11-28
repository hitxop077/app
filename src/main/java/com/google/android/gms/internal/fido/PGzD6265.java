package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.math.RoundingMode;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PGzD6265 extends AliKj1I {
    public final Character dUI84;
    public final LksRT6 osx7Pl0E;

    public PGzD6265(LksRT6 lksRT6, Character ch2) {
        this.osx7Pl0E = lksRT6;
        if (ch2 != null && lksRT6.aXYSYCVY('=')) {
            throw new IllegalArgumentException(Lx1jI.eszJ2B0a("Padding character %s was already in alphabet", ch2));
        }
        this.dUI84 = ch2;
    }

    @Override // com.google.android.gms.internal.fido.AliKj1I
    public final int aXYSYCVY(int i10) {
        LksRT6 lksRT6 = this.osx7Pl0E;
        return lksRT6.ivfTYNl * GMtmhHQ.eszJ2B0a(i10, lksRT6.osx7Pl0E, RoundingMode.CEILING);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof PGzD6265) {
            PGzD6265 pGzD6265 = (PGzD6265) obj;
            if (this.osx7Pl0E.equals(pGzD6265.osx7Pl0E)) {
                Character ch2 = this.dUI84;
                Character ch3 = pGzD6265.dUI84;
                if (ch2 == ch3) {
                    return true;
                }
                if (ch2 != null && ch2.equals(ch3)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.fido.AliKj1I
    public void eszJ2B0a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        JQAVH.ivfTYNl(0, i11, bArr.length);
        while (i12 < i11) {
            ivfTYNl(appendable, bArr, i12, Math.min(this.osx7Pl0E.osx7Pl0E, i11 - i12));
            i12 += this.osx7Pl0E.osx7Pl0E;
        }
    }

    public final int hashCode() {
        int iHashCode = this.osx7Pl0E.hashCode();
        Character ch2 = this.dUI84;
        return iHashCode ^ (ch2 == null ? 0 : ch2.hashCode());
    }

    public final void ivfTYNl(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        JQAVH.ivfTYNl(i10, i10 + i11, bArr.length);
        int i12 = 0;
        JQAVH.eLbhX59K(i11 <= this.osx7Pl0E.osx7Pl0E);
        long j10 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            j10 = (j10 | ((long) (bArr[i10 + i13] & UByte.MAX_VALUE))) << 8;
        }
        int i14 = ((i11 + 1) * 8) - this.osx7Pl0E.zDWsfFRp;
        while (i12 < i11 * 8) {
            LksRT6 lksRT6 = this.osx7Pl0E;
            appendable.append(lksRT6.eszJ2B0a(lksRT6.eLbhX59K & ((int) (j10 >>> (i14 - i12)))));
            i12 += this.osx7Pl0E.zDWsfFRp;
        }
        if (this.dUI84 != null) {
            while (i12 < this.osx7Pl0E.osx7Pl0E * 8) {
                this.dUI84.getClass();
                appendable.append('=');
                i12 += this.osx7Pl0E.zDWsfFRp;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        sb2.append(this.osx7Pl0E);
        if (8 % this.osx7Pl0E.zDWsfFRp != 0) {
            if (this.dUI84 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(this.dUI84);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public PGzD6265(String str, String str2, Character ch2) {
        this(new LksRT6(str, str2.toCharArray()), ch2);
    }
}
