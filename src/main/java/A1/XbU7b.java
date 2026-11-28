package A1;

import p729y1.GU39Hcg;
import p729y1.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public p729y1.XbU7b aXYSYCVY;
    public JQAVH eLbhX59K;
    public GU39Hcg eszJ2B0a;
    public AAnYcst ivfTYNl;
    public int zDWsfFRp = -1;

    public static boolean aXYSYCVY(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public void dUI84(JQAVH jqavh) {
        this.eLbhX59K = jqavh;
    }

    public void eLbhX59K(p729y1.XbU7b xbU7b) {
        this.aXYSYCVY = xbU7b;
    }

    public AAnYcst eszJ2B0a() {
        return this.ivfTYNl;
    }

    public void ivfTYNl(AAnYcst aAnYcst) {
        this.ivfTYNl = aAnYcst;
    }

    public void osx7Pl0E(GU39Hcg gU39Hcg) {
        this.eszJ2B0a = gU39Hcg;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.eszJ2B0a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.aXYSYCVY);
        sb2.append("\n version: ");
        sb2.append(this.eLbhX59K);
        sb2.append("\n maskPattern: ");
        sb2.append(this.zDWsfFRp);
        if (this.ivfTYNl == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.ivfTYNl);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }

    public void zDWsfFRp(int i10) {
        this.zDWsfFRp = i10;
    }
}
