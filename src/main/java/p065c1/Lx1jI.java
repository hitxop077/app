package p065c1;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends Gyx10a {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String ivfTYNl;
    public final Map mTWLV;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String q1ORKN;
    public final String qLLw0g;
    public final String rjljd6i;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final String yxejkub;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public Lx1jI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map map) {
        super(NUIvmoc.PRODUCT);
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
        this.dUI84 = str6;
        this.oZ7qYn = str7;
        this.rjljd6i = str8;
        this.zPJpxWz = str9;
        this.qLLw0g = str10;
        this.q1ORKN = str11;
        this.uTIfLNK0 = str12;
        this.uYRSwDm = str13;
        this.yxejkub = str14;
        this.mTWLV = map;
    }

    public static boolean ivfTYNl(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int osx7Pl0E(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return ivfTYNl(this.eLbhX59K, lx1jI.eLbhX59K) && ivfTYNl(this.zDWsfFRp, lx1jI.zDWsfFRp) && ivfTYNl(this.ivfTYNl, lx1jI.ivfTYNl) && ivfTYNl(this.osx7Pl0E, lx1jI.osx7Pl0E) && ivfTYNl(this.oZ7qYn, lx1jI.oZ7qYn) && ivfTYNl(this.rjljd6i, lx1jI.rjljd6i) && ivfTYNl(this.zPJpxWz, lx1jI.zPJpxWz) && ivfTYNl(this.qLLw0g, lx1jI.qLLw0g) && ivfTYNl(this.q1ORKN, lx1jI.q1ORKN) && ivfTYNl(this.uTIfLNK0, lx1jI.uTIfLNK0) && ivfTYNl(this.uYRSwDm, lx1jI.uYRSwDm) && ivfTYNl(this.yxejkub, lx1jI.yxejkub) && ivfTYNl(this.mTWLV, lx1jI.mTWLV);
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        return String.valueOf(this.aXYSYCVY);
    }

    public int hashCode() {
        return (((((((((((osx7Pl0E(this.eLbhX59K) ^ osx7Pl0E(this.zDWsfFRp)) ^ osx7Pl0E(this.ivfTYNl)) ^ osx7Pl0E(this.osx7Pl0E)) ^ osx7Pl0E(this.oZ7qYn)) ^ osx7Pl0E(this.rjljd6i)) ^ osx7Pl0E(this.zPJpxWz)) ^ osx7Pl0E(this.qLLw0g)) ^ osx7Pl0E(this.q1ORKN)) ^ osx7Pl0E(this.uTIfLNK0)) ^ osx7Pl0E(this.uYRSwDm)) ^ osx7Pl0E(this.yxejkub)) ^ osx7Pl0E(this.mTWLV);
    }
}
