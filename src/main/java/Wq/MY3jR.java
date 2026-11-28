package Wq;

import Hq.GU39Hcg;
import java.io.EOFException;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p090cr.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static final char[] eszJ2B0a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static /* synthetic */ String aXYSYCVY(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        if ((i12 & 32) != 0) {
            z12 = false;
        }
        if ((i12 & 64) != 0) {
            z13 = false;
        }
        return eszJ2B0a(str, i10, i11, str2, z10, z11, z12, z13);
    }

    public static /* synthetic */ String dUI84(String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return osx7Pl0E(str, i10, i11, z10);
    }

    public static final String eLbhX59K(String str, int i10, int i11, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        int iCharCount = i10;
        while (iCharCount < i11) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || StringsKt.contains$default((CharSequence) encodeSet, (char) iCodePointAt, false, 2, (Object) null) || ((iCodePointAt == 37 && (!z10 || (z11 && !ivfTYNl(str, iCharCount, i11)))) || (iCodePointAt == 43 && z12)))) {
                N1vNRFSd n1vNRFSd = new N1vNRFSd();
                n1vNRFSd.supclA(str, i10, iCharCount);
                oZ7qYn(n1vNRFSd, str, iCharCount, i11, encodeSet, z10, z11, z12, z13, charset);
                return n1vNRFSd.jdF33N();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String eszJ2B0a(String str, int i10, int i11, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        return zDWsfFRp(str, i10, i11, encodeSet, z10, z11, z12, z13, null, 128, null);
    }

    public static final boolean ivfTYNl(String str, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i12 = i10 + 2;
        return i12 < i11 && str.charAt(i10) == '%' && GU39Hcg.mK94T(str.charAt(i10 + 1)) != -1 && GU39Hcg.mK94T(str.charAt(i12)) != -1;
    }

    public static final void oZ7qYn(N1vNRFSd n1vNRFSd, String input, int i10, int i11, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        N1vNRFSd n1vNRFSd2 = null;
        while (i10 < i11) {
            int iCodePointAt = input.codePointAt(i10);
            if (z10 && (iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 12 || iCodePointAt == 13)) {
                Unit unit = Unit.INSTANCE;
            } else {
                String str = XbU7b.ANY_NON_NULL_MARKER;
                if (iCodePointAt == 32 && encodeSet == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                    n1vNRFSd.p5ixf7A(XbU7b.ANY_NON_NULL_MARKER);
                } else if (iCodePointAt == 43 && z12) {
                    if (!z10) {
                        str = "%2B";
                    }
                    n1vNRFSd.p5ixf7A(str);
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || StringsKt.contains$default((CharSequence) encodeSet, (char) iCodePointAt, false, 2, (Object) null) || (iCodePointAt == 37 && (!z10 || (z11 && !ivfTYNl(input, i10, i11)))))) {
                    if (n1vNRFSd2 == null) {
                        n1vNRFSd2 = new N1vNRFSd();
                    }
                    if (charset == null || Intrinsics.areEqual(charset, Charsets.UTF_8)) {
                        n1vNRFSd2.tLvuDX9(iCodePointAt);
                    } else {
                        n1vNRFSd2.pwNLHN6(input, i10, Character.charCount(iCodePointAt) + i10, charset);
                    }
                    while (!n1vNRFSd2.d3penA()) {
                        byte b10 = n1vNRFSd2.readByte();
                        int i12 = b10 & UByte.MAX_VALUE;
                        n1vNRFSd.bJd1xA(37);
                        char[] cArr = eszJ2B0a;
                        n1vNRFSd.bJd1xA(cArr[(i12 >> 4) & 15]);
                        n1vNRFSd.bJd1xA(cArr[b10 & 15]);
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    n1vNRFSd.tLvuDX9(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    public static final String osx7Pl0E(String str, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (int i12 = i10; i12 < i11; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                N1vNRFSd n1vNRFSd = new N1vNRFSd();
                n1vNRFSd.supclA(str, i10, i12);
                rjljd6i(n1vNRFSd, str, i12, i11, z10);
                return n1vNRFSd.jdF33N();
            }
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void rjljd6i(N1vNRFSd n1vNRFSd, String encoded, int i10, int i11, boolean z10) {
        int i12;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        while (i10 < i11) {
            int iCodePointAt = encoded.codePointAt(i10);
            if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                int iMK94T = GU39Hcg.mK94T(encoded.charAt(i10 + 1));
                int iMK94T2 = GU39Hcg.mK94T(encoded.charAt(i12));
                if (iMK94T == -1 || iMK94T2 == -1) {
                    n1vNRFSd.tLvuDX9(iCodePointAt);
                    i10 += Character.charCount(iCodePointAt);
                } else {
                    n1vNRFSd.bJd1xA((iMK94T << 4) + iMK94T2);
                    i10 = Character.charCount(iCodePointAt) + i12;
                }
            } else if (iCodePointAt == 43 && z10) {
                n1vNRFSd.bJd1xA(32);
                i10++;
            } else {
                n1vNRFSd.tLvuDX9(iCodePointAt);
                i10 += Character.charCount(iCodePointAt);
            }
        }
    }

    public static /* synthetic */ String zDWsfFRp(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        if ((i12 & 32) != 0) {
            z12 = false;
        }
        if ((i12 & 64) != 0) {
            z13 = false;
        }
        if ((i12 & 128) != 0) {
            charset = null;
        }
        return eLbhX59K(str, i10, i11, str2, z10, z11, z12, z13, charset);
    }
}
