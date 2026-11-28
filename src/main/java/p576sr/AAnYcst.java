package p576sr;

import java.math.BigInteger;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public Jg4Z0Io9 fdmP9GD;
    public VI3TfJlk gmzPK;
    public BigInteger njNibPNp;
    public MY3jR vo5p9AUA;
    public VI3TfJlk xINpNt2d;
    public Jg4Z0Io9 zYD7SXW6;

    public AAnYcst(AliKj1I aliKj1I) {
        this.njNibPNp = BigInteger.valueOf(0L);
        int i10 = 0;
        if (aliKj1I.ceTXybVl(0) instanceof AfGFIA) {
            AfGFIA afGFIA = (AfGFIA) aliKj1I.ceTXybVl(0);
            if (!afGFIA.dhljW() || afGFIA.kOOHmYh() != 0) {
                throw new IllegalArgumentException("object parse error");
            }
            this.njNibPNp = VI3TfJlk.fk0tr(afGFIA.getLoadedObject()).ceTXybVl();
            i10 = 1;
        }
        this.vo5p9AUA = MY3jR.zDWsfFRp(aliKj1I.ceTXybVl(i10));
        this.gmzPK = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(i10 + 1));
        this.zYD7SXW6 = Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(i10 + 2));
        this.xINpNt2d = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(i10 + 3));
        this.fdmP9GD = Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(i10 + 4));
    }

    public static AAnYcst q1ORKN(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public MY3jR dUI84() {
        return this.vo5p9AUA;
    }

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.zYD7SXW6.egsKh());
    }

    public byte[] qLLw0g() {
        return MY3jR.oZ7qYn(this.fdmP9GD.egsKh());
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(6);
        if (this.njNibPNp.compareTo(BigInteger.valueOf(0L)) != 0) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, new VI3TfJlk(this.njNibPNp)));
        }
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        w7Cnq5.eszJ2B0a(this.xINpNt2d);
        w7Cnq5.eszJ2B0a(this.fdmP9GD);
        return new FjjWA4N(w7Cnq5);
    }

    public BigInteger yxejkub() {
        return this.xINpNt2d.ceTXybVl();
    }

    public BigInteger zDWsfFRp() {
        return this.gmzPK.ceTXybVl();
    }
}
