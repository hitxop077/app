package p065c1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends Gyx10a {
    public final String[] aXYSYCVY;
    public final String[] eLbhX59K;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public XR9Xco(String str, String str2, String str3, String str4) {
        super(NUIvmoc.SMS);
        this.aXYSYCVY = new String[]{str};
        this.eLbhX59K = new String[]{str2};
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
    }

    public String dUI84() {
        return this.zDWsfFRp;
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(100);
        Gyx10a.zDWsfFRp(this.aXYSYCVY, sb2);
        Gyx10a.eLbhX59K(this.zDWsfFRp, sb2);
        Gyx10a.eLbhX59K(this.ivfTYNl, sb2);
        return sb2.toString();
    }

    public String ivfTYNl() {
        return this.ivfTYNl;
    }

    public String[] osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public XR9Xco(String[] strArr, String[] strArr2, String str, String str2) {
        super(NUIvmoc.SMS);
        this.aXYSYCVY = strArr;
        this.eLbhX59K = strArr2;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
    }
}
