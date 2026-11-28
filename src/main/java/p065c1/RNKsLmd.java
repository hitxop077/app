package p065c1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd extends Gyx10a {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final boolean ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final String zDWsfFRp;

    public RNKsLmd(String str, String str2, String str3, boolean z10, String str4, String str5, String str6, String str7) {
        super(NUIvmoc.WIFI);
        this.aXYSYCVY = str2;
        this.eLbhX59K = str;
        this.zDWsfFRp = str3;
        this.ivfTYNl = z10;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = str6;
        this.rjljd6i = str7;
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(80);
        Gyx10a.eLbhX59K(this.aXYSYCVY, sb2);
        Gyx10a.eLbhX59K(this.eLbhX59K, sb2);
        Gyx10a.eLbhX59K(this.zDWsfFRp, sb2);
        Gyx10a.eLbhX59K(Boolean.toString(this.ivfTYNl), sb2);
        return sb2.toString();
    }

    public String ivfTYNl() {
        return this.eLbhX59K;
    }

    public String osx7Pl0E() {
        return this.aXYSYCVY;
    }
}
