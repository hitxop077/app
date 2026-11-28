package p181fs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public Jg4Z0Io9 njNibPNp;

    public AAnYcst(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I.size() == 1 ? (Jg4Z0Io9) aliKj1I.ceTXybVl(0) : null;
    }

    public static AAnYcst ivfTYNl(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(1);
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        if (jg4Z0Io9 != null) {
            w7Cnq5.eszJ2B0a(jg4Z0Io9);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] zDWsfFRp() {
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        if (jg4Z0Io9 != null) {
            return MY3jR.oZ7qYn(jg4Z0Io9.egsKh());
        }
        return null;
    }

    public AAnYcst(byte[] bArr) {
        this.njNibPNp = new BcXKTU(MY3jR.oZ7qYn(bArr));
    }
}
