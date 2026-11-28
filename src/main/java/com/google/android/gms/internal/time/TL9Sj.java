package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class TL9Sj extends MF0hzK {
    public static final String eszJ2B0a;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        eszJ2B0a = property;
    }

    public static int zDWsfFRp(String str, int i10) {
        while (i10 < str.length()) {
            int i11 = i10 + 1;
            if (str.charAt(i10) != '%') {
                i10 = i11;
            } else {
                if (i11 >= str.length()) {
                    throw BfwhFBL.zzd("trailing unquoted '%' character", str, i10);
                }
                char cCharAt = str.charAt(i11);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i10;
                }
                i10 += 2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.time.MF0hzK
    public final void aXYSYCVY(StringBuilder sb2, String str, int i10, int i11) {
        int i12 = i10;
        while (i10 < i11) {
            int i13 = i10 + 1;
            if (str.charAt(i10) == '%') {
                if (i13 == i11) {
                    break;
                }
                char cCharAt = str.charAt(i13);
                if (cCharAt == '%') {
                    sb2.append((CharSequence) str, i12, i13);
                } else if (cCharAt == 'n') {
                    sb2.append((CharSequence) str, i12, i10);
                    sb2.append(eszJ2B0a);
                }
                i12 = i10 + 2;
                i10 = i12;
            }
            i10 = i13;
        }
        if (i12 < i11) {
            sb2.append((CharSequence) str, i12, i11);
        }
    }

    public abstract int eLbhX59K(WNxFDvX wNxFDvX, int i10, String str, int i11, int i12, int i13);

    @Override // com.google.android.gms.internal.time.MF0hzK
    public final void eszJ2B0a(WNxFDvX wNxFDvX) {
        int i10;
        char cCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        String strZPJpxWz = wNxFDvX.zPJpxWz();
        int iZDWsfFRp = zDWsfFRp(strZPJpxWz, 0);
        int i15 = 0;
        int i16 = -1;
        while (iZDWsfFRp >= 0) {
            int i17 = iZDWsfFRp + 1;
            int i18 = i17;
            int i19 = 0;
            while (true) {
                if (i18 >= strZPJpxWz.length()) {
                    throw BfwhFBL.zzd("unterminated parameter", strZPJpxWz, iZDWsfFRp);
                }
                i10 = i18 + 1;
                cCharAt = strZPJpxWz.charAt(i18);
                char c10 = (char) (cCharAt - '0');
                if (c10 < '\n') {
                    i19 = (i19 * 10) + c10;
                    if (i19 >= 1000000) {
                        throw BfwhFBL.zzc("index too large", strZPJpxWz, iZDWsfFRp, i10);
                    }
                    i18 = i10;
                }
            }
            if (cCharAt == '$') {
                if (i18 - i17 == 0) {
                    throw BfwhFBL.zzc("missing index", strZPJpxWz, iZDWsfFRp, i10);
                }
                if (strZPJpxWz.charAt(i17) == '0') {
                    throw BfwhFBL.zzc("index has leading zero", strZPJpxWz, iZDWsfFRp, i10);
                }
                int i20 = i19 - 1;
                if (i10 == strZPJpxWz.length()) {
                    throw BfwhFBL.zzd("unterminated parameter", strZPJpxWz, iZDWsfFRp);
                }
                strZPJpxWz.charAt(i10);
                i14 = i15;
                i13 = i18 + 2;
                i11 = i10;
                i12 = i20;
            } else if (cCharAt != '<') {
                int i21 = i15 + 1;
                i11 = i17;
                i12 = i15;
                i13 = i10;
                i14 = i21;
            } else {
                if (i16 == -1) {
                    throw BfwhFBL.zzc("invalid relative parameter", strZPJpxWz, iZDWsfFRp, i10);
                }
                if (i10 == strZPJpxWz.length()) {
                    throw BfwhFBL.zzd("unterminated parameter", strZPJpxWz, iZDWsfFRp);
                }
                strZPJpxWz.charAt(i10);
                i14 = i15;
                i13 = i18 + 2;
                i11 = i10;
                i12 = i16;
            }
            int i22 = i13 - 1;
            while (true) {
                if (i22 >= strZPJpxWz.length()) {
                    throw BfwhFBL.zzd("unterminated parameter", strZPJpxWz, iZDWsfFRp);
                }
                if (((char) ((strZPJpxWz.charAt(i22) & (-33)) - 65)) < 26) {
                    break;
                } else {
                    i22++;
                }
            }
            WNxFDvX wNxFDvX2 = wNxFDvX;
            iZDWsfFRp = zDWsfFRp(strZPJpxWz, eLbhX59K(wNxFDvX2, i12, strZPJpxWz, iZDWsfFRp, i11, i22));
            wNxFDvX = wNxFDvX2;
            i16 = i12;
            i15 = i14;
        }
    }
}
