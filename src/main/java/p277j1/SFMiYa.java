package p277j1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends RFQ3AA8 {
    @Override // p277j1.RFQ3AA8
    public int eLbhX59K(char c10, StringBuilder sb2) {
        if (c10 == '\r') {
            sb2.append((char) 0);
        } else if (c10 == ' ') {
            sb2.append((char) 3);
        } else if (c10 == '*') {
            sb2.append((char) 1);
        } else if (c10 == '>') {
            sb2.append((char) 2);
        } else if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
        } else if (c10 < 'A' || c10 > 'Z') {
            JQAVH.ivfTYNl(c10);
        } else {
            sb2.append((char) (c10 - '3'));
        }
        return 1;
    }

    @Override // p277j1.RFQ3AA8, p277j1.W7Cnq5
    public void eszJ2B0a(GU39Hcg gU39Hcg) {
        StringBuilder sb2 = new StringBuilder();
        while (gU39Hcg.rjljd6i()) {
            char cELbhX59K = gU39Hcg.eLbhX59K();
            gU39Hcg.zDWsfFRp++;
            eLbhX59K(cELbhX59K, sb2);
            if (sb2.length() % 3 == 0) {
                RFQ3AA8.dUI84(gU39Hcg, sb2);
                if (JQAVH.uYRSwDm(gU39Hcg.zDWsfFRp(), gU39Hcg.zDWsfFRp, ivfTYNl()) != ivfTYNl()) {
                    gU39Hcg.yxejkub(0);
                    break;
                }
            }
        }
        osx7Pl0E(gU39Hcg, sb2);
    }

    @Override // p277j1.RFQ3AA8
    public int ivfTYNl() {
        return 3;
    }

    @Override // p277j1.RFQ3AA8
    public void osx7Pl0E(GU39Hcg gU39Hcg, StringBuilder sb2) {
        gU39Hcg.mTWLV();
        int iEszJ2B0a = gU39Hcg.dUI84().eszJ2B0a() - gU39Hcg.eszJ2B0a();
        gU39Hcg.zDWsfFRp -= sb2.length();
        if (gU39Hcg.osx7Pl0E() > 1 || iEszJ2B0a > 1 || gU39Hcg.osx7Pl0E() != iEszJ2B0a) {
            gU39Hcg.jAM6dcNA((char) 254);
        }
        if (gU39Hcg.ivfTYNl() < 0) {
            gU39Hcg.yxejkub(0);
        }
    }
}
