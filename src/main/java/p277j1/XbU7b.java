package p277j1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements W7Cnq5 {
    public static void aXYSYCVY(char c10, StringBuilder sb2) {
        if (c10 >= ' ' && c10 <= '?') {
            sb2.append(c10);
        } else if (c10 < '@' || c10 > '^') {
            JQAVH.ivfTYNl(c10);
        } else {
            sb2.append((char) (c10 - '@'));
        }
    }

    private static String eLbhX59K(CharSequence charSequence, int i10) {
        int length = charSequence.length() - i10;
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(i10) << 18) + ((length >= 2 ? charSequence.charAt(i10 + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i10 + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i10 + 3) : (char) 0);
        char c10 = (char) ((iCharAt >> 16) & 255);
        char c11 = (char) ((iCharAt >> 8) & 255);
        char c12 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c10);
        if (length >= 2) {
            sb2.append(c11);
        }
        if (length >= 3) {
            sb2.append(c12);
        }
        return sb2.toString();
    }

    public static void ivfTYNl(GU39Hcg gU39Hcg, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                gU39Hcg.yxejkub(0);
                return;
            }
            boolean z10 = true;
            if (length == 1) {
                gU39Hcg.mTWLV();
                int iEszJ2B0a = gU39Hcg.dUI84().eszJ2B0a() - gU39Hcg.eszJ2B0a();
                int iOsx7Pl0E = gU39Hcg.osx7Pl0E();
                if (iOsx7Pl0E > iEszJ2B0a) {
                    gU39Hcg.rJCQt16(gU39Hcg.eszJ2B0a() + 1);
                    iEszJ2B0a = gU39Hcg.dUI84().eszJ2B0a() - gU39Hcg.eszJ2B0a();
                }
                if (iOsx7Pl0E <= iEszJ2B0a && iEszJ2B0a <= 2) {
                    gU39Hcg.yxejkub(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i10 = length - 1;
            String strELbhX59K = eLbhX59K(charSequence, 0);
            if (gU39Hcg.rjljd6i() || i10 > 2) {
                z10 = false;
            }
            if (i10 <= 2) {
                gU39Hcg.rJCQt16(gU39Hcg.eszJ2B0a() + i10);
                if (gU39Hcg.dUI84().eszJ2B0a() - gU39Hcg.eszJ2B0a() >= 3) {
                    gU39Hcg.rJCQt16(gU39Hcg.eszJ2B0a() + strELbhX59K.length());
                    z10 = false;
                }
            }
            if (z10) {
                gU39Hcg.qLLw0g();
                gU39Hcg.zDWsfFRp -= i10;
            } else {
                gU39Hcg.rtsRj(strELbhX59K);
            }
            gU39Hcg.yxejkub(0);
        } catch (Throwable th2) {
            gU39Hcg.yxejkub(0);
            throw th2;
        }
    }

    @Override // p277j1.W7Cnq5
    public void eszJ2B0a(GU39Hcg gU39Hcg) {
        StringBuilder sb2 = new StringBuilder();
        while (gU39Hcg.rjljd6i()) {
            aXYSYCVY(gU39Hcg.eLbhX59K(), sb2);
            gU39Hcg.zDWsfFRp++;
            if (sb2.length() >= 4) {
                gU39Hcg.rtsRj(eLbhX59K(sb2, 0));
                sb2.delete(0, 4);
                if (JQAVH.uYRSwDm(gU39Hcg.zDWsfFRp(), gU39Hcg.zDWsfFRp, zDWsfFRp()) != zDWsfFRp()) {
                    gU39Hcg.yxejkub(0);
                    break;
                }
            }
        }
        sb2.append((char) 31);
        ivfTYNl(gU39Hcg, sb2);
    }

    public int zDWsfFRp() {
        return 4;
    }
}
