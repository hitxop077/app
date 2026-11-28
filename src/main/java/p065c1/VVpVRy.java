package p065c1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends Gyx10a {
    public final double aXYSYCVY;
    public final double eLbhX59K;
    public final String ivfTYNl;
    public final double zDWsfFRp;

    public VVpVRy(double d10, double d11, double d12, String str) {
        super(NUIvmoc.GEO);
        this.aXYSYCVY = d10;
        this.eLbhX59K = d11;
        this.zDWsfFRp = d12;
        this.ivfTYNl = str;
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.aXYSYCVY);
        sb2.append(", ");
        sb2.append(this.eLbhX59K);
        if (this.zDWsfFRp > 0.0d) {
            sb2.append(", ");
            sb2.append(this.zDWsfFRp);
            sb2.append('m');
        }
        if (this.ivfTYNl != null) {
            sb2.append(" (");
            sb2.append(this.ivfTYNl);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
