package tmwql;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final String aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final boolean oZ7qYn;
    public final List osx7Pl0E;
    public int rjljd6i;
    public final List zDWsfFRp;

    public HicDZW(String str, String str2, int i10, List list, int i11, List list2, boolean z10, boolean z11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = i10;
        this.zDWsfFRp = list;
        this.ivfTYNl = i11;
        this.osx7Pl0E = list2;
        this.dUI84 = z10;
        this.oZ7qYn = z11;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final JQAVH dUI84() {
        int i10;
        if (this.rjljd6i >= this.zDWsfFRp.size() && (i10 = this.ivfTYNl) >= 0) {
            this.rjljd6i = i10;
        }
        if (this.rjljd6i >= this.zDWsfFRp.size()) {
            return null;
        }
        List list = this.zDWsfFRp;
        int i11 = this.rjljd6i;
        this.rjljd6i = i11 + 1;
        Lx1jI lx1jI = (Lx1jI) list.get(i11);
        Integer numAXYSYCVY = lx1jI.aXYSYCVY();
        int iIntValue = numAXYSYCVY != null ? numAXYSYCVY.intValue() : -1;
        Integer numELbhX59K = lx1jI.eLbhX59K();
        int iIntValue2 = numELbhX59K != null ? numELbhX59K.intValue() : -1;
        Integer numEszJ2B0a = lx1jI.eszJ2B0a();
        return new JQAVH(iIntValue, iIntValue2, numEszJ2B0a != null ? numEszJ2B0a.intValue() : -1, this.aXYSYCVY, this.eLbhX59K);
    }

    public final List eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final boolean ivfTYNl() {
        return this.dUI84;
    }

    public final boolean osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
