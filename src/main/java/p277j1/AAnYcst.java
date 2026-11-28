package p277j1;

import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements W7Cnq5 {
    public static char eLbhX59K(char c10, int i10) {
        int i11 = c10 + ((i10 * Constants.ACTION_CAPTCHA_VIEWER) % 255) + 1;
        return i11 <= 255 ? (char) i11 : (char) (i11 - 256);
    }

    public int aXYSYCVY() {
        return 5;
    }

    @Override // p277j1.W7Cnq5
    public void eszJ2B0a(GU39Hcg gU39Hcg) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (gU39Hcg.rjljd6i()) {
            sb2.append(gU39Hcg.eLbhX59K());
            gU39Hcg.zDWsfFRp++;
            if (JQAVH.uYRSwDm(gU39Hcg.zDWsfFRp(), gU39Hcg.zDWsfFRp, aXYSYCVY()) != aXYSYCVY()) {
                gU39Hcg.yxejkub(0);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iEszJ2B0a = gU39Hcg.eszJ2B0a() + length + 1;
        gU39Hcg.rJCQt16(iEszJ2B0a);
        boolean z10 = gU39Hcg.dUI84().eszJ2B0a() - iEszJ2B0a > 0;
        if (gU39Hcg.rjljd6i() || z10) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb2.length();
        for (int i10 = 0; i10 < length2; i10++) {
            gU39Hcg.jAM6dcNA(eLbhX59K(sb2.charAt(i10), gU39Hcg.eszJ2B0a() + 1));
        }
    }
}
