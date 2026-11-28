package p277j1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements W7Cnq5 {
    public static char aXYSYCVY(char c10, char c11) {
        if (JQAVH.osx7Pl0E(c10) && JQAVH.osx7Pl0E(c11)) {
            return (char) (((c10 - '0') * 10) + (c11 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c10 + c11);
    }

    public int eLbhX59K() {
        return 0;
    }

    @Override // p277j1.W7Cnq5
    public void eszJ2B0a(GU39Hcg gU39Hcg) {
        if (JQAVH.eszJ2B0a(gU39Hcg.zDWsfFRp(), gU39Hcg.zDWsfFRp) >= 2) {
            gU39Hcg.jAM6dcNA(aXYSYCVY(gU39Hcg.zDWsfFRp().charAt(gU39Hcg.zDWsfFRp), gU39Hcg.zDWsfFRp().charAt(gU39Hcg.zDWsfFRp + 1)));
            gU39Hcg.zDWsfFRp += 2;
            return;
        }
        char cELbhX59K = gU39Hcg.eLbhX59K();
        int iUYRSwDm = JQAVH.uYRSwDm(gU39Hcg.zDWsfFRp(), gU39Hcg.zDWsfFRp, eLbhX59K());
        if (iUYRSwDm == eLbhX59K()) {
            if (!JQAVH.dUI84(cELbhX59K)) {
                gU39Hcg.jAM6dcNA((char) (cELbhX59K + 1));
                gU39Hcg.zDWsfFRp++;
                return;
            } else {
                gU39Hcg.jAM6dcNA((char) 235);
                gU39Hcg.jAM6dcNA((char) (cELbhX59K - 127));
                gU39Hcg.zDWsfFRp++;
                return;
            }
        }
        if (iUYRSwDm == 1) {
            gU39Hcg.jAM6dcNA((char) 230);
            gU39Hcg.yxejkub(1);
            return;
        }
        if (iUYRSwDm == 2) {
            gU39Hcg.jAM6dcNA((char) 239);
            gU39Hcg.yxejkub(2);
            return;
        }
        if (iUYRSwDm == 3) {
            gU39Hcg.jAM6dcNA((char) 238);
            gU39Hcg.yxejkub(3);
        } else if (iUYRSwDm == 4) {
            gU39Hcg.jAM6dcNA((char) 240);
            gU39Hcg.yxejkub(4);
        } else {
            if (iUYRSwDm != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iUYRSwDm)));
            }
            gU39Hcg.jAM6dcNA((char) 231);
            gU39Hcg.yxejkub(5);
        }
    }
}
