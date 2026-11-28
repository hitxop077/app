package p065c1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J extends Gyx10a {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String ivfTYNl;
    public final int oZ7qYn;
    public final String osx7Pl0E;
    public final char rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public Qq2TyU2J(String str, String str2, String str3, String str4, String str5, String str6, int i10, char c10, String str7) {
        super(NUIvmoc.VIN);
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
        this.dUI84 = str6;
        this.oZ7qYn = i10;
        this.rjljd6i = c10;
        this.zPJpxWz = str7;
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.eLbhX59K);
        sb2.append(' ');
        sb2.append(this.zDWsfFRp);
        sb2.append(' ');
        sb2.append(this.ivfTYNl);
        sb2.append('\n');
        String str = this.osx7Pl0E;
        if (str != null) {
            sb2.append(str);
            sb2.append(' ');
        }
        sb2.append(this.oZ7qYn);
        sb2.append(' ');
        sb2.append(this.rjljd6i);
        sb2.append(' ');
        sb2.append(this.zPJpxWz);
        sb2.append('\n');
        return sb2.toString();
    }
}
