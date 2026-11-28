package tbabm;

import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;

    public LNd998w(int i10, int i11, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = str;
    }

    public static LNd998w eszJ2B0a(ZKBAd zKBAd) {
        String str;
        zKBAd.sVizei(2);
        int iJdF33N = zKBAd.jdF33N();
        int i10 = iJdF33N >> 1;
        int iJdF33N2 = ((zKBAd.jdF33N() >> 3) & 31) | ((iJdF33N & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iJdF33N2 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(str.length() + 24 + str2.length());
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(iJdF33N2);
        return new LNd998w(i10, iJdF33N2, sb2.toString());
    }
}
