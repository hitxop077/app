package coil3;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {
    public static /* synthetic */ EY5bX aXYSYCVY(String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = UjGBKKw.gmzPK;
        }
        return eszJ2B0a(str, str2, str3, str4, str5, str6);
    }

    public static final EY5bX dUI84(String str, String str2, String str3) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        String strSubstring5;
        boolean z10 = true;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = 0;
        while (i15 < str.length()) {
            char cCharAt = str.charAt(i15);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i12 == -1 && i10 == -1) {
                            i12 = i15 + 1;
                        }
                    } else if (z10 && i12 == -1 && i10 == -1) {
                        int i16 = i15 + 2;
                        if (i16 < str2.length() && str2.charAt(i15 + 1) == '/' && str2.charAt(i16) == '/') {
                            i13 = i15 + 3;
                            z10 = false;
                            i14 = i15;
                            i15 = i16;
                        } else if (Intrinsics.areEqual(str, str2)) {
                            i11 = i15 + 1;
                            i14 = i15;
                            i15 = i11;
                            i13 = i15;
                        }
                    }
                } else if (i11 == -1 && i12 == -1 && i10 == -1) {
                    i11 = i13 == -1 ? 0 : i15;
                    z10 = false;
                }
            } else if (i10 == -1) {
                i10 = i15 + 1;
            }
            i15++;
        }
        int i17 = IntCompanionObject.MAX_VALUE;
        int iMin = Math.min(i10 == -1 ? Integer.MAX_VALUE : i10 - 1, str.length());
        int iMin2 = Math.min(i12 == -1 ? Integer.MAX_VALUE : i12 - 1, iMin);
        if (i13 != -1) {
            strSubstring2 = str.substring(0, i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (i11 != -1) {
                i17 = i11;
            }
            strSubstring = str.substring(i13, Math.min(i17, iMin2));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        if (i11 != -1) {
            strSubstring3 = str.substring(i11, iMin2);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        } else {
            strSubstring3 = null;
        }
        if (i12 != -1) {
            strSubstring4 = str.substring(i12, iMin);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        } else {
            strSubstring4 = null;
        }
        if (i10 != -1) {
            strSubstring5 = str.substring(i10, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
        } else {
            strSubstring5 = null;
        }
        byte[] bArr = new byte[Math.max(0, Math.max(ivfTYNl(strSubstring2), Math.max(ivfTYNl(strSubstring), Math.max(ivfTYNl(strSubstring3), Math.max(ivfTYNl(strSubstring4), ivfTYNl(strSubstring5))))) - 2)];
        return new EY5bX(str, str3, strSubstring2 != null ? oZ7qYn(strSubstring2, bArr) : null, strSubstring != null ? oZ7qYn(strSubstring, bArr) : null, strSubstring3 != null ? oZ7qYn(strSubstring3, bArr) : null, strSubstring4 != null ? oZ7qYn(strSubstring4, bArr) : null, strSubstring5 != null ? oZ7qYn(strSubstring5, bArr) : null);
    }

    public static final String eLbhX59K(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append(':');
        }
        if (str2 != null) {
            sb2.append("//");
            sb2.append(str2);
        }
        if (str3 != null) {
            sb2.append(str3);
        }
        if (str4 != null) {
            sb2.append('?');
            sb2.append(str4);
        }
        if (str5 != null) {
            sb2.append('#');
            sb2.append(str5);
        }
        return sb2.toString();
    }

    public static final EY5bX eszJ2B0a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null && str2 == null && str3 == null && str4 == null && str5 == null) {
            throw new IllegalArgumentException("At least one of scheme, authority, path, query, or fragment must be non-null.");
        }
        return new EY5bX(eLbhX59K(str, str2, str3, str4, str5), str6, str, str2, str3, str4, str5);
    }

    public static final int ivfTYNl(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    public static final String oZ7qYn(String str, byte[] bArr) {
        byte[] bArr2;
        int length = str.length();
        int i10 = 0;
        int iMax = Math.max(0, length - 2);
        int i11 = 0;
        while (true) {
            if (i10 < iMax) {
                bArr2 = bArr;
                if (str.charAt(i10) == '%') {
                    int i12 = i10 + 3;
                    try {
                        String strSubstring = str.substring(i10 + 1, i12);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        bArr2[i11] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
                        i11++;
                        bArr = bArr2;
                        i10 = i12;
                    } catch (NumberFormatException unused) {
                        bArr2[i11] = (byte) str.charAt(i10);
                        i11++;
                        i10++;
                        bArr = bArr2;
                    }
                }
            } else {
                if (i10 == i11) {
                    return str;
                }
                if (i10 >= length) {
                    return StringsKt.decodeToString$default(bArr, 0, i11, false, 5, null);
                }
                bArr2 = bArr;
            }
            bArr2[i11] = (byte) str.charAt(i10);
            i11++;
            i10++;
            bArr = bArr2;
        }
    }

    public static final List osx7Pl0E(EY5bX eY5bX) {
        String strAXYSYCVY = eY5bX.aXYSYCVY();
        if (strAXYSYCVY == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int iIndexOf$default = -1;
        while (iIndexOf$default < strAXYSYCVY.length()) {
            int i10 = iIndexOf$default + 1;
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) strAXYSYCVY, '/', i10, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = strAXYSYCVY.length();
            }
            String strSubstring = strAXYSYCVY.substring(i10, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
        }
        return arrayList;
    }

    public static final EY5bX rjljd6i(String str, String str2) {
        String str3;
        String str4;
        if (Intrinsics.areEqual(str2, "/")) {
            str3 = str;
            str4 = str2;
        } else {
            str3 = str;
            str4 = str2;
            str = StringsKt.replace$default(str3, str4, "/", false, 4, (Object) null);
        }
        return dUI84(str, str3, str4);
    }

    public static final String zDWsfFRp(EY5bX eY5bX) {
        List listOsx7Pl0E = osx7Pl0E(eY5bX);
        if (listOsx7Pl0E.isEmpty()) {
            return null;
        }
        String strAXYSYCVY = eY5bX.aXYSYCVY();
        Intrinsics.checkNotNull(strAXYSYCVY);
        return CollectionsKt.joinToString$default(listOsx7Pl0E, eY5bX.zDWsfFRp(), StringsKt.startsWith$default(strAXYSYCVY, eY5bX.zDWsfFRp(), false, 2, (Object) null) ? eY5bX.zDWsfFRp() : "", null, 0, null, null, 60, null);
    }

    public static /* synthetic */ EY5bX zPJpxWz(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = UjGBKKw.gmzPK;
        }
        return rjljd6i(str, str2);
    }
}
