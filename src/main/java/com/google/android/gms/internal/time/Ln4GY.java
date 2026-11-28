package com.google.android.gms.internal.time;

import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Ln4GY extends TL9Sj {
    public static final TL9Sj aXYSYCVY = new Ln4GY();

    public static TL9Sj ivfTYNl() {
        return aXYSYCVY;
    }

    @Override // com.google.android.gms.internal.time.TL9Sj
    public final int eLbhX59K(WNxFDvX wNxFDvX, int i10, String str, int i11, int i12, int i13) {
        JWMyM jWMyMIvfTYNl;
        char cCharAt = str.charAt(i13);
        S9Hj6Bxi s9Hj6BxiDUI84 = S9Hj6Bxi.dUI84(str, i12, i13, (cCharAt & ' ') == 0);
        KPH7ZX6 kph7zx6Zzc = KPH7ZX6.zzc(cCharAt);
        int i14 = i13 + 1;
        if (kph7zx6Zzc != null) {
            if (!s9Hj6BxiDUI84.rjljd6i(kph7zx6Zzc)) {
                throw BfwhFBL.zzc("invalid format specifier", str, i11, i14);
            }
            jWMyMIvfTYNl = Y1YjOjK6.ivfTYNl(i10, kph7zx6Zzc, s9Hj6BxiDUI84);
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!s9Hj6BxiDUI84.q1ORKN(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, false)) {
                throw BfwhFBL.zzc("invalid format specification", str, i11, i14);
            }
            int i15 = i13 + 2;
            if (i15 > str.length()) {
                throw BfwhFBL.zza("truncated format specifier", str, i11);
            }
            RVhqXS rVhqXSZzb = RVhqXS.zzb(str.charAt(i14));
            if (rVhqXSZzb == null) {
                throw BfwhFBL.zza("illegal date/time conversion", str, i14);
            }
            jWMyMIvfTYNl = Ic4QO.ivfTYNl(rVhqXSZzb, s9Hj6BxiDUI84, i10);
            i14 = i15;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw BfwhFBL.zzc("invalid format specification", str, i11, i14);
            }
            if (!s9Hj6BxiDUI84.q1ORKN(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, false)) {
                throw BfwhFBL.zzc("invalid format specification", str, i11, i14);
            }
            jWMyMIvfTYNl = new EqoNERY(s9Hj6BxiDUI84, i10, s9Hj6BxiDUI84);
        }
        wNxFDvX.qLLw0g(i11, i14, jWMyMIvfTYNl);
        return i14;
    }
}
