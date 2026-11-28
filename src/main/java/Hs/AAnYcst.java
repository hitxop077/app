package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public byte[] njNibPNp;

    public AAnYcst(AliKj1I aliKj1I) {
        this.njNibPNp = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(0)).egsKh());
    }

    public static AAnYcst zDWsfFRp(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] ivfTYNl() {
        return wt.MY3jR.oZ7qYn(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        return new FjjWA4N(w7Cnq5);
    }

    public AAnYcst(byte[] bArr) {
        this.njNibPNp = bArr;
    }
}
