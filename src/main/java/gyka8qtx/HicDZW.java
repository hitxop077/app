package gyka8qtx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class HicDZW extends RFQ3AA8 {
    public double ivfTYNl;
    public double zDWsfFRp;

    public HicDZW(String str) {
        this.eszJ2B0a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.zDWsfFRp = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i10 = iIndexOf2 + 1;
        this.ivfTYNl = Double.parseDouble(str.substring(i10, str.indexOf(44, i10)).trim());
    }

    @Override // gyka8qtx.RFQ3AA8
    public double aXYSYCVY(double d10) {
        return zDWsfFRp(d10);
    }

    @Override // gyka8qtx.RFQ3AA8
    public double eszJ2B0a(double d10) {
        return ivfTYNl(d10);
    }

    public final double ivfTYNl(double d10) {
        double d11 = this.ivfTYNl;
        return d10 < d11 ? (d11 * d10) / (d10 + (this.zDWsfFRp * (d11 - d10))) : ((1.0d - d11) * (d10 - 1.0d)) / ((1.0d - d10) - (this.zDWsfFRp * (d11 - d10)));
    }

    public final double zDWsfFRp(double d10) {
        double d11 = this.ivfTYNl;
        if (d10 < d11) {
            double d12 = this.zDWsfFRp;
            return ((d12 * d11) * d11) / ((((d11 - d10) * d12) + d10) * ((d12 * (d11 - d10)) + d10));
        }
        double d13 = this.zDWsfFRp;
        return (((d11 - 1.0d) * d13) * (d11 - 1.0d)) / (((((-d13) * (d11 - d10)) - d10) + 1.0d) * ((((-d13) * (d11 - d10)) - d10) + 1.0d));
    }
}
