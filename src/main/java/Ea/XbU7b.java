package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class XbU7b extends RFQ3AA8 implements O5Z56VT6 {
    public final String fdmP9GD;

    public XbU7b(String str, int i10, long j10, String str2) {
        super(str, IMpOqqn.pz7TsV, i10, j10);
        this.fdmP9GD = (String) p269io.netty.util.internal.VVpVRy.eLbhX59K(str2, "hostname");
    }

    @Override // Ea.O5Z56VT6
    public String eLbhX59K() {
        return this.fdmP9GD;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(this));
        sb2.append('(');
        IMpOqqn iMpOqqnEszJ2B0a = eszJ2B0a();
        sb2.append(name().isEmpty() ? "<root>" : name());
        sb2.append(' ');
        sb2.append(aXYSYCVY());
        sb2.append(' ');
        StringBuilder sbIvfTYNl = U080F.ivfTYNl(sb2, zDWsfFRp());
        sbIvfTYNl.append(' ');
        sbIvfTYNl.append(iMpOqqnEszJ2B0a.dUI84());
        sb2.append(' ');
        sb2.append(this.fdmP9GD);
        return sb2.toString();
    }
}
