package p409na;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class I1KGSb0S {
    public static final void aXYSYCVY(EY5bX eY5bX, String str, int i10, int i11, boolean z10) {
        int i12;
        int i13;
        int lastIndex = StringsKt.getLastIndex(str);
        int i14 = 0;
        if (i10 <= lastIndex) {
            int i15 = -1;
            int i16 = i10;
            int i17 = i16;
            while (i14 != i11) {
                char cCharAt = str.charAt(i17);
                if (cCharAt == '&') {
                    eszJ2B0a(eY5bX, str, i16, i15, i17, z10);
                    i14++;
                    i15 = -1;
                    i16 = i17 + 1;
                } else if (cCharAt == '=' && i15 == -1) {
                    i15 = i17;
                }
                if (i17 != lastIndex) {
                    i17++;
                } else {
                    i13 = i16;
                    i12 = i15;
                }
            }
            return;
        }
        i12 = -1;
        i13 = i10;
        if (i14 == i11) {
            return;
        }
        eszJ2B0a(eY5bX, str, i13, i12, str.length(), z10);
    }

    public static final ZKBAd eLbhX59K(String query, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(query, "query");
        if (i10 > StringsKt.getLastIndex(query)) {
            return ZKBAd.aXYSYCVY.eszJ2B0a();
        }
        ZKBAd.MY3jR mY3jR = ZKBAd.aXYSYCVY;
        EY5bX eY5bXAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, null);
        aXYSYCVY(eY5bXAXYSYCVY, query, i10, i11, z10);
        return eY5bXAXYSYCVY.build();
    }

    public static final void eszJ2B0a(EY5bX eY5bX, String str, int i10, int i11, int i12, boolean z10) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String str2 = vCeOCsg.cBfIT;
        if (i11 == -1) {
            int iOsx7Pl0E = osx7Pl0E(i10, i12, str);
            int iIvfTYNl = ivfTYNl(iOsx7Pl0E, i12, str);
            if (iIvfTYNl > iOsx7Pl0E) {
                if (z10) {
                    strSubstring3 = XbU7b.qLLw0g(str, iOsx7Pl0E, iIvfTYNl, false, null, 12, null);
                } else {
                    strSubstring3 = str.substring(iOsx7Pl0E, iIvfTYNl);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, str2);
                }
                eY5bX.eLbhX59K(strSubstring3, CollectionsKt.emptyList());
                return;
            }
            return;
        }
        int iOsx7Pl0E2 = osx7Pl0E(i10, i11, str);
        int iIvfTYNl2 = ivfTYNl(iOsx7Pl0E2, i11, str);
        if (iIvfTYNl2 > iOsx7Pl0E2) {
            if (z10) {
                strSubstring = XbU7b.qLLw0g(str, iOsx7Pl0E2, iIvfTYNl2, false, null, 12, null);
            } else {
                strSubstring = str.substring(iOsx7Pl0E2, iIvfTYNl2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
            }
            int iOsx7Pl0E3 = osx7Pl0E(i11 + 1, i12, str);
            int iIvfTYNl3 = ivfTYNl(iOsx7Pl0E3, i12, str);
            if (z10) {
                strSubstring2 = XbU7b.qLLw0g(str, iOsx7Pl0E3, iIvfTYNl3, true, null, 8, null);
            } else {
                strSubstring2 = str.substring(iOsx7Pl0E3, iIvfTYNl3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, str2);
            }
            eY5bX.zDWsfFRp(strSubstring, strSubstring2);
        }
    }

    public static final int ivfTYNl(int i10, int i11, CharSequence charSequence) {
        while (i11 > i10 && CharsKt.isWhitespace(charSequence.charAt(i11 - 1))) {
            i11--;
        }
        return i11;
    }

    public static final int osx7Pl0E(int i10, int i11, CharSequence charSequence) {
        while (i10 < i11 && CharsKt.isWhitespace(charSequence.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    public static /* synthetic */ ZKBAd zDWsfFRp(String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 1000;
        }
        if ((i12 & 8) != 0) {
            z10 = true;
        }
        return eLbhX59K(str, i10, i11, z10);
    }
}
