package com.squareup.timessquare;

import java.util.Date;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR {
    public final int aXYSYCVY;
    public boolean dUI84;
    public final boolean eLbhX59K;
    public final Date eszJ2B0a;
    public final boolean ivfTYNl;
    public EnumC1302MY3jR oZ7qYn;
    public final boolean osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: com.squareup.timessquare.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1302MY3jR {
        NONE,
        FIRST,
        MIDDLE,
        LAST
    }

    public MY3jR(Date date, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, EnumC1302MY3jR enumC1302MY3jR) {
        this.eszJ2B0a = date;
        this.eLbhX59K = z10;
        this.osx7Pl0E = z11;
        this.dUI84 = z14;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
        this.aXYSYCVY = i10;
        this.oZ7qYn = enumC1302MY3jR;
    }

    public EnumC1302MY3jR aXYSYCVY() {
        return this.oZ7qYn;
    }

    public boolean dUI84() {
        return this.zDWsfFRp;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public Date eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public boolean ivfTYNl() {
        return this.dUI84;
    }

    public boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    public boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public void rjljd6i(EnumC1302MY3jR enumC1302MY3jR) {
        this.oZ7qYn = enumC1302MY3jR;
    }

    public String toString() {
        return "MonthCellDescriptor{date=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + ", isCurrentMonth=" + this.eLbhX59K + ", isSelected=" + this.zDWsfFRp + ", isToday=" + this.ivfTYNl + ", isSelectable=" + this.osx7Pl0E + ", isHighlighted=" + this.dUI84 + ", rangeState=" + this.oZ7qYn + '}';
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K;
    }

    public void zPJpxWz(boolean z10) {
        this.zDWsfFRp = z10;
    }
}
