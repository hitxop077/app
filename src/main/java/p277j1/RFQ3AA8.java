package p277j1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements W7Cnq5 {
    public static void dUI84(GU39Hcg gU39Hcg, StringBuilder sb2) {
        gU39Hcg.rtsRj(zDWsfFRp(sb2, 0));
        sb2.delete(0, 3);
    }

    public static String zDWsfFRp(CharSequence charSequence, int i10) {
        int iCharAt = (charSequence.charAt(i10) * 1600) + (charSequence.charAt(i10 + 1) * '(') + charSequence.charAt(i10 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    public final int aXYSYCVY(GU39Hcg gU39Hcg, StringBuilder sb2, StringBuilder sb3, int i10) {
        int length = sb2.length();
        sb2.delete(length - i10, length);
        gU39Hcg.zDWsfFRp--;
        int iELbhX59K = eLbhX59K(gU39Hcg.eLbhX59K(), sb3);
        gU39Hcg.qLLw0g();
        return iELbhX59K;
    }

    public int eLbhX59K(char c10, StringBuilder sb2) {
        if (c10 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
            return 1;
        }
        if (c10 >= 'A' && c10 <= 'Z') {
            sb2.append((char) (c10 - '3'));
            return 1;
        }
        if (c10 < ' ') {
            sb2.append((char) 0);
            sb2.append(c10);
            return 2;
        }
        if (c10 >= '!' && c10 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '!'));
            return 2;
        }
        if (c10 >= ':' && c10 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '+'));
            return 2;
        }
        if (c10 >= '[' && c10 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - 'E'));
            return 2;
        }
        if (c10 < '`' || c10 > 127) {
            sb2.append("\u0001\u001e");
            return eLbhX59K((char) (c10 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c10 - '`'));
        return 2;
    }

    @Override // p277j1.W7Cnq5
    public void eszJ2B0a(GU39Hcg gU39Hcg) {
        StringBuilder sb2 = new StringBuilder();
        while (gU39Hcg.rjljd6i()) {
            char cELbhX59K = gU39Hcg.eLbhX59K();
            gU39Hcg.zDWsfFRp++;
            int iELbhX59K = eLbhX59K(cELbhX59K, sb2);
            int iEszJ2B0a = gU39Hcg.eszJ2B0a() + ((sb2.length() / 3) << 1);
            gU39Hcg.rJCQt16(iEszJ2B0a);
            int iEszJ2B0a2 = gU39Hcg.dUI84().eszJ2B0a() - iEszJ2B0a;
            if (!gU39Hcg.rjljd6i()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && (iEszJ2B0a2 < 2 || iEszJ2B0a2 > 2)) {
                    iELbhX59K = aXYSYCVY(gU39Hcg, sb2, sb3, iELbhX59K);
                }
                while (sb2.length() % 3 == 1 && ((iELbhX59K <= 3 && iEszJ2B0a2 != 1) || iELbhX59K > 3)) {
                    iELbhX59K = aXYSYCVY(gU39Hcg, sb2, sb3, iELbhX59K);
                }
                break;
            }
            if (sb2.length() % 3 == 0 && JQAVH.uYRSwDm(gU39Hcg.zDWsfFRp(), gU39Hcg.zDWsfFRp, ivfTYNl()) != ivfTYNl()) {
                gU39Hcg.yxejkub(0);
                break;
            }
        }
        osx7Pl0E(gU39Hcg, sb2);
    }

    public int ivfTYNl() {
        return 1;
    }

    public void osx7Pl0E(GU39Hcg gU39Hcg, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int iEszJ2B0a = gU39Hcg.eszJ2B0a() + length;
        gU39Hcg.rJCQt16(iEszJ2B0a);
        int iEszJ2B0a2 = gU39Hcg.dUI84().eszJ2B0a() - iEszJ2B0a;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                dUI84(gU39Hcg, sb2);
            }
            if (gU39Hcg.rjljd6i()) {
                gU39Hcg.jAM6dcNA((char) 254);
            }
        } else if (iEszJ2B0a2 == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                dUI84(gU39Hcg, sb2);
            }
            if (gU39Hcg.rjljd6i()) {
                gU39Hcg.jAM6dcNA((char) 254);
            }
            gU39Hcg.zDWsfFRp--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb2.length() >= 3) {
                dUI84(gU39Hcg, sb2);
            }
            if (iEszJ2B0a2 > 0 || gU39Hcg.rjljd6i()) {
                gU39Hcg.jAM6dcNA((char) 254);
            }
        }
        gU39Hcg.yxejkub(0);
    }
}
